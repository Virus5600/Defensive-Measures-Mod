package com.virus5600.defensive_measures.entity.turrets.interfaces;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import com.virus5600.defensive_measures.DefensiveMeasures;
import com.virus5600.defensive_measures._util.MathUtil;
import com.virus5600.defensive_measures.entity.turrets.TurretEntity;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Contract for {@link TurretEntity turrets} that fire parabolic / indirect-fire arcs over
 * obstacles (such as the Trebuchet Platform or Howitzer).
 * <br><br>
 * Provides reusable arc-clearance simulation ({@link #canArcReach(LivingEntity)}) and a
 * target-goal factory ({@link #createIndirectTargetGoal}) that ignores direct line-of-sight
 * while filtering out targets blocked by caves, roofs, or tall terrain.
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public interface IndirectFireTurret {
	/**
	 * Minimum allowed interval (in ticks) for periodic arc re-checking on an already-locked target.
	 * Any non-zero interval below this value is disabled and reverted to staying locked.
	 */
	int MIN_ARC_RECHECK_TICKS = 20;

	// ///////////////// //
	// INTERFACE METHODS //
	// ///////////////// //

	/**
	 * Returns the {@link TurretEntity} implementing this interface.
	 */
	TurretEntity getTurretEntity();

	/**
	 * Returns the per-tick gravity applied to the turret's current projectile.
	 */
	double getProjectileGravity();

	/**
	 * Returns the per-tick drag multiplier applied to the turret's current projectile.
	 */
	double getProjectileDrag();

	/**
	 * Calculates the launch angle (in degrees) for firing at the given target.
	 */
	float getLaunchAngle(LivingEntity target);

	// /////////////// //
	// DEFAULT METHODS //
	// /////////////// //

	/**
	 * Minimum distance (in blocks) between a simulated impact point and the target's center
	 * that still counts as a valid hit.
	 */
	default double getMinArcHitTolerance() {
		return 1.5;
	}

	/**
	 * Effective hit tolerance (in blocks) for the current projectile. Subclasses firing explosive
	 * ammo can override this to return {@code Math.max(getMinArcHitTolerance(), effectiveRadius)}.
	 */
	default double getArcHitTolerance() {
		return this.getMinArcHitTolerance();
	}

	/**
	 * Interval (in ticks) between periodic arc re-checks while locked onto a target.
	 * Defaults to {@code 0} (stay locked once acquired). Any value below {@value #MIN_ARC_RECHECK_TICKS}
	 * ticks disables re-checking and reverts to staying locked.
	 */
	default int getArcRecheckIntervalTicks() {
		return 0;
	}

	/**
	 * Resolves and validates {@link #getArcRecheckIntervalTicks()}, logging a debug notice if a
	 * non-zero interval below {@value #MIN_ARC_RECHECK_TICKS} ticks was requested.
	 */
	default int resolveArcRecheckInterval() {
		int interval = this.getArcRecheckIntervalTicks();
		if (interval != 0 && interval < MIN_ARC_RECHECK_TICKS) {
			DefensiveMeasures.LOGGER.debug(
				"Arc re-check interval ({} ticks) for {} is below the minimum of {} ticks; re-check removed and reverted to staying locked.",
				interval,
				this.getTurretEntity().getType().toShortString(),
				MIN_ARC_RECHECK_TICKS
			);
			return 0;
		}

		return interval;
	}

	/**
	 * Number of simulated projectile ticks bundled into each block-collision raycast.
	 */
	default int getArcStepTicks() {
		return 4;
	}

	/**
	 * Maximum number of nearest valid candidates to run arc simulation on per target scan.
	 */
	default int getMaxArcCandidates() {
		return 12;
	}

	/**
	 * Computes the world-space launch origin for a shot aimed at {@code target}, rotating the
	 * barrel offset toward the target's horizontal direction rather than the turret's current yaw.
	 */
	default Vec3 getArcLaunchOrigin(LivingEntity target) {
		TurretEntity turret = this.getTurretEntity();
		Vec3 barrelOffset = turret.getCurrentBarrel(false);
		double dx = target.getX() - turret.getX();
		double dz = target.getZ() - turret.getZ();
		float targetYaw = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;

		return MathUtil.getRelativePos(
			turret.getEyePosition(),
			barrelOffset.x(), barrelOffset.y(), barrelOffset.z(),
			-targetYaw, 0.0F
		);
	}

	/**
	 * Simulates the parabolic arc from this turret to {@code target} and returns {@code true} if
	 * the shot reaches the target (or impacts within {@link #getArcHitTolerance()} of it) without
	 * being obstructed along the flight path.
	 */
	default boolean canArcReach(LivingEntity target) {
		TurretEntity turret = this.getTurretEntity();
		Level level = turret.level();

		if (target == null || !target.isAlive() || target.level() != level) {
			return false;
		}

		double minRange = turret.getMinAttackRange();
		double maxRange = turret.getMaxAttackRange();
		double distSq = turret.distanceToSqr(target);

		if (distSq < minRange * minRange || distSq > maxRange * maxRange) {
			return false;
		}

		Vec3 origin = this.getArcLaunchOrigin(target);
		Vec3 targetCenter = target.getBoundingBox().getCenter();
		double tolerance = Math.max(this.getMinArcHitTolerance(), this.getArcHitTolerance());
		double toleranceSq = tolerance * tolerance;
		AABB targetHitBox = target.getBoundingBox().inflate(tolerance);

		double grav = this.getProjectileGravity();
		double drag = this.getProjectileDrag();

		// Fallback for zero-gravity projectiles: direct collision raycast.
		if (grav <= 0.0) {
			BlockHitResult hit = level.clip(new ClipContext(origin, targetCenter, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, turret));
			return hit.getType() == HitResult.Type.MISS
				|| hit.getLocation().distanceToSqr(targetCenter) <= toleranceSq;
		}

		double rawVx = targetCenter.x - origin.x;
		double rawVz = targetCenter.z - origin.z;
		double dy = targetCenter.y - origin.y;
		double horizontalDist = Math.sqrt(rawVx * rawVx + rawVz * rawVz);

		if (horizontalDist < 1.0E-4) {
			return false;
		}

		double dirX = rawVx / horizontalDist;
		double dirZ = rawVz / horizontalDist;
		double tanTheta = Math.tan(MathUtil.degToRad(this.getLaunchAngle(target)));

		int iterations = (int) Math.clamp(horizontalDist * 0.5, 16, 32);
		int maxTicks = (int) Math.clamp(horizontalDist * 3, 100, 600);

		double lo = 0.01, hi = 50.0, vH = 1.0;

		for (int i = 0; i < iterations; i++) {
			vH = (lo + hi) / 2.0;

			double simX = 0, simY = 0, simVY = vH * tanTheta;
			double simVH = vH;

			for (int t = 0; t < maxTicks; t++) {
				simVY -= grav;
				simVY *= drag;
				simVH *= drag;
				simY += simVY;
				simX += simVH;

				boolean isPastPeak = simVY < 0;
				boolean hasReachedTargetY = (dy >= 0) ? (simY >= dy) : (simY <= dy);

				if (isPastPeak && hasReachedTargetY) {
					break;
				}
			}

			if (simX < horizontalDist - 0.1) {
				lo = vH;
			}
			else {
				hi = vH;
			}
		}

		// Step along the solved trajectory and raycast in coarse chunks.
		int stepTicks = Math.max(1, this.getArcStepTicks());
		double simX = 0, simY = 0, simVY = vH * tanTheta;
		double simVH = vH;
		Vec3 segStart = origin;

		for (int t = 1; t <= maxTicks; t++) {
			simVY -= grav;
			simVY *= drag;
			simVH *= drag;
			simY += simVY;
			simX += simVH;

			Vec3 pos = new Vec3(
				origin.x + dirX * simX,
				origin.y + simY,
				origin.z + dirZ * simX
			);

			boolean fellPastTarget = simVY < 0 && pos.y < target.getY() - tolerance;
			boolean isCheckTick = (t % stepTicks == 0) || fellPastTarget || t == maxTicks;

			if (isCheckTick) {
				BlockHitResult blockHit = level.clip(
					new ClipContext(segStart, pos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, turret)
				);

				Optional<Vec3> entityHit = targetHitBox.clip(segStart, pos);

				if (blockHit.getType() == HitResult.Type.BLOCK) {
					double blockHitDistSq = segStart.distanceToSqr(blockHit.getLocation());

					// Hit the target (or its tolerance box) before hitting a block behind it.
					if (entityHit.isPresent() && segStart.distanceToSqr(entityHit.get()) <= blockHitDistSq) {
						return true;
					}

					// Otherwise valid only if the block impact is within hit/splash tolerance of the target.
					return blockHit.getLocation().distanceToSqr(targetCenter) <= toleranceSq;
				}

				if (entityHit.isPresent() || targetHitBox.contains(pos)) {
					return true;
				}

				segStart = pos;

				if (fellPastTarget) {
					break;
				}
			}
		}

		return false;
	}

	/**
	 * Finds the nearest candidate matching {@code conditions} whose parabolic arc is unobstructed,
	 * evaluating at most {@link #getMaxArcCandidates()} nearest entities.
	 */
	@Nullable
	default <T extends LivingEntity> T findNearestArcReachableTarget(
		ServerLevel level,
		Class<T> targetType,
		AABB searchArea,
		TargetingConditions conditions
	) {
		TurretEntity turret = this.getTurretEntity();
		double minRangeSq = turret.getMinAttackRange() * turret.getMinAttackRange();
		double maxRangeSq = turret.getMaxAttackRange() * turret.getMaxAttackRange();

		List<? extends T> rawEntities;
		if (targetType == Player.class || targetType == ServerPlayer.class) {
			@SuppressWarnings("unchecked")
			List<? extends T> players = (List<? extends T>) level.players();
			rawEntities = players;
		}
		else {
			rawEntities = level.getEntitiesOfClass(targetType, searchArea, _ -> true);
		}

		List<T> candidates = new ArrayList<>();
		for (T candidate : rawEntities) {
			double distSq = turret.distanceToSqr(candidate);
			if (distSq < minRangeSq || distSq > maxRangeSq) {
				continue;
			}

			if (conditions.test(level, turret, candidate)) {
				candidates.add(candidate);
			}
		}

		candidates.sort(Comparator.comparingDouble(turret::distanceToSqr));

		int limit = Math.min(candidates.size(), this.getMaxArcCandidates());
		for (int i = 0; i < limit; i++) {
			T candidate = candidates.get(i);

			if (this.canArcReach(candidate)) {
				return candidate;
			}
		}

		return null;
	}

	/**
	 * Creates a {@link NearestAttackableTargetGoal} pre-configured for indirect fire: ignores
	 * direct line-of-sight, acquires the nearest arc-reachable target, and optionally re-checks
	 * arc clearance if {@link #getArcRecheckIntervalTicks()} is at least {@value #MIN_ARC_RECHECK_TICKS}.
	 */
	default <T extends LivingEntity> NearestAttackableTargetGoal<T> createIndirectTargetGoal(
		Class<T> targetType,
		int randomInterval,
		@Nullable TargetingConditions.Selector selector
	) {
		TurretEntity turret = this.getTurretEntity();
		int recheckInterval = this.resolveArcRecheckInterval();

		return new NearestAttackableTargetGoal<>(
			turret, targetType, randomInterval,
			false, false,
			selector
		) {
			private int recheckTicks = 0;

			{
				this.targetConditions.ignoreLineOfSight();
			}

			@Override
			protected void findTarget() {
				ServerLevel level = getServerLevel(this.mob);
				double followDist = this.getFollowDistance();
				this.target = IndirectFireTurret.this.findNearestArcReachableTarget(
					level,
					this.targetType,
					this.getTargetSearchArea(followDist),
					this.targetConditions.range(followDist)
				);
			}

			@Override
			public void start() {
				this.recheckTicks = 0;

				super.start();
			}

			@Override
			public boolean canContinueToUse() {
				if (!super.canContinueToUse()) {
					return false;
				}

				if (recheckInterval >= MIN_ARC_RECHECK_TICKS && ++this.recheckTicks >= recheckInterval) {
					this.recheckTicks = 0;
					LivingEntity currentTarget = this.mob.getTarget();

					return currentTarget != null && IndirectFireTurret.this.canArcReach(currentTarget);
				}

				return true;
			}
		};
	}
}
