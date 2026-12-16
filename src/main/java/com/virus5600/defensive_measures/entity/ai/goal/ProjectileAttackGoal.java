package com.virus5600.defensive_measures.entity.ai.goal;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.phys.Vec3;

import com.virus5600.defensive_measures._util.MathUtil;
import com.virus5600.defensive_measures.entity.turrets.TurretEntity;

import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

/**
 * Literally a copy of {@link net.minecraft.world.entity.ai.goal.RangedAttackGoal ProjectileAttackGoal}
 * aside from some additional timing related methods to allow for more control over what the entity
 * is doing during the attack. This goal is primarily designed to work on
 * {@link TurretEntity turret entities} that can shoot projectiles at a target.
 * <br><br>
 * Specifically, the methods that are tailored-fit for the turret entities are:
 *
 * <ul>
 * 	<li>
 * 	    {@link #canUse()} to determine if the turret can start attacking the target.<br>
 * 		This method is modified to also check if the target is within the rotation limits of the turret.
 * 	</li>
 *
 * 	<li>
 *		{@link #tick()} to determine what the turret should be doing every tick.<br>
 * 		This method is modified to also check if the target is within the rotation limits of the turret.
 * 	</li>
 *
 * 	<li>
 * 		{@link #getShootingPitch(LivingEntity, boolean)} to calculate the initial pitch angle in degrees for
 * 		the shooter to aim at the target.<br>
 * 		This is due to the use of {@link TurretEntity.TurretProjectileVelocity} class to calculate
 * 		the projectile velocity based on the target's position and the turret's position.
 * 	</li>
 *
 * 	<li>
 * 		{@link #getShootingYaw(LivingEntity, boolean)} to calculate the initial yaw angle in degrees for
 * 		the shooter to aim at the target.<br>
 * 		This is due to the use of {@link TurretEntity.TurretProjectileVelocity} class to calculate
 * 		the projectile velocity based on the target's position and the turret's position.
 * 	</li>
 *
 * 	<li>
 * 		{@link #isWithinRotationLimit(LivingEntity)} to determine if the target is within the
 * 		rotation limits of the turret.<br>
 * 		This is due to the use of {@link TurretEntity.TurretProjectileVelocity} class to calculate
 * 		the projectile velocity based on the target's position and the turret's position.
 * 	</li>
 * </ul>
 *
 * @see net.minecraft.world.entity.ai.goal.RangedAttackGoal ProjectileAttackGoal
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class ProjectileAttackGoal extends RangedAttackGoal {
	@Nullable private LivingEntity target;
	private int updateCountdownTicks = -1;
	private int seenTargetTicks;
	private int minIntervalTicks;
	private int maxIntervalTicks;
	protected BiFunction<TurretEntity, LivingEntity, Boolean> additionalCondition = (_, _) -> true;
	protected BiConsumer<TurretEntity, LivingEntity> onFailedCondition = (_, _) -> {};
	public boolean checkRotationLimit = true;

	private final TurretEntity mob;
	private final RangedAttackMob owner;
	private final double mobSpeed;
	private final float maxShootRange;
	private final float minShootRange;
	private final float squaredMaxShootRange;
	private final float squaredMinShootRange;

	public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int intervalTicks, float maxShootRange) {
		this(mob, mobSpeed, intervalTicks, intervalTicks, maxShootRange);
	}

	public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int intervalTicks, float maxShootRange, float minShootRange) {
		this(mob, mobSpeed, intervalTicks, intervalTicks, maxShootRange, minShootRange);
	}

	public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int minIntervalTicks, int maxIntervalTicks, float maxShootRange) {
		this(mob, mobSpeed, minIntervalTicks, maxIntervalTicks, maxShootRange, 0.1F);
	}

	public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int minIntervalTicks, int maxIntervalTicks, float maxShootRange, float minShootRange) {
		super(mob, mobSpeed, minIntervalTicks, maxIntervalTicks, maxShootRange);

		if (!(mob instanceof LivingEntity)) {
			throw new IllegalArgumentException("ProjectileAttackGoal requires Mob implements RangedAttackMob");
		} else {
			this.owner = mob;
			this.mob = (TurretEntity) mob;
			this.mobSpeed = mobSpeed;
			this.minIntervalTicks = minIntervalTicks;
			this.maxIntervalTicks = maxIntervalTicks;
			this.maxShootRange = maxShootRange;
			this.minShootRange = minShootRange;
			this.squaredMaxShootRange = maxShootRange * maxShootRange;
			this.squaredMinShootRange = minShootRange * minShootRange;
			this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
		}
	}

	@Override
	public boolean canUse() {
		LivingEntity livingEntity = this.mob.getTarget();
		if (livingEntity != null &&
			livingEntity.isAlive() &&
			(this.isWithinRotationLimit(livingEntity) || !this.checkRotationLimit)
		) {
			this.target = livingEntity;
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean canContinueToUse() {
		if (this.target != null) {
			return this.canUse() || this.target.isAlive() && !this.mob.getNavigation().isDone();
		}
		return false;
	}

	@Override
	public void stop() {
		this.target = null;
		this.seenTargetTicks = 0;
		this.updateCountdownTicks = -1;
		this.mob.setTrackedShooting(false);
	}

	@Override
	public void tick() {
		if (this.target != null) {
			double squaredDistance = this.mob.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
			boolean canBeSeen = (this.mob.getSensing().hasLineOfSight(this.target) && this.isWithinRotationLimit(this.target)) || !this.checkRotationLimit;
			boolean isPastMaxRange = squaredDistance > (double) this.squaredMaxShootRange,
				isPastMinRange = squaredDistance < (double) this.squaredMinShootRange,
				isInRange = !isPastMaxRange && !isPastMinRange,
				isStillSeen = this.seenTargetTicks >= 5;

			if (canBeSeen) {
				this.seenTargetTicks++;
			} else {
				this.seenTargetTicks = 0;
			}

			if (isInRange && isStillSeen) {
				this.mob.getNavigation().stop();
			} else {
				this.mob.getNavigation().moveTo(this.target, this.mobSpeed);
			}

			float minPitch = -this.mob.getMaxHeadXRot();
			float maxPitch = -this.mob.getMinHeadXRot();
			float minYaw = -this.mob.getMaxHeadYRot();
			float maxYaw = -this.mob.getMinHeadYRot();

			this.mob.setTrackedShooting(false);
			this.mob.getLookControl().lookAt(
				this.target,
				minYaw, maxYaw,
				minPitch, maxPitch
			);

			if (--this.updateCountdownTicks == 0) {
				if (!canBeSeen) {
					return;
				}

				float nextShotScaler = (float) Math.sqrt(squaredDistance) / this.maxShootRange;
				float pullProgress = Mth.clamp(nextShotScaler, 0.1F, 1.0F);

				if (!this.passesAdditionalCondition(this.target)) {
					this.onFailedCondition.accept(this.mob, this.target);
					this.updateCountdownTicks = Mth.floor(nextShotScaler * (float) (this.maxIntervalTicks - this.minIntervalTicks) + (float) this.minIntervalTicks);
					return;
				}

				this.mob.setTrackedShooting(true);
				this.owner.performRangedAttack(this.target, pullProgress);
				this.updateCountdownTicks = Mth.floor(nextShotScaler * (float) (this.maxIntervalTicks - this.minIntervalTicks) + (float) this.minIntervalTicks);
			} else if (this.updateCountdownTicks < 0) {
				this.mob.setTrackedShooting(false);
				this.updateCountdownTicks = Mth.floor(
					Mth.lerp(Math.sqrt(squaredDistance) / (double) this.maxShootRange, this.minIntervalTicks, this.maxIntervalTicks)
				);
			}
		}
	}

	/**
	 * Determines if the entity is locked into a target but not yet
	 * attacking it.
	 * <br><br>
	 * For more control over the countdown ticks, use {@link #isLockedButNotAttacking(int) isLockedButNotAttacking(int)}.
	 *
	 * @return {@code true} if the entity is locked into a target but
	 * not yet attacking it, {@code false} otherwise.
	 *
	 * @see #isLockedButNotAttacking(int)
	 */
	public boolean isLockedButNotAttacking() {
		return this.isLockedButNotAttacking(0);
	}

	/**
	 * Determines if the entity is locked into a target but not yet
	 * attacking it. The {@code allowance} parameter allows for a lee-way
	 * in the countdown ticks before the entity is considered locked in.
	 *
	 * @param allowance The amount of tick allowance before the countdown reaches 0.
	 *
	 * @return {@code true} if the entity is locked into a target but
	 * not yet attacking it, {@code false} otherwise.
	 */
	public boolean isLockedButNotAttacking(int allowance) {
		return this.updateCountdownTicks > allowance;
	}

	/**
	 * Gets the current countdown ticks for the attack. This
	 * allows for more flexibility in determining what the entity
	 * will do during the attack.
	 *
	 * @return The current countdown ticks for the attack.
	 */
	public int getUpdateCountdownTicks() {
		return this.updateCountdownTicks;
	}

	public float getMaxAttackRange() {
		return this.maxShootRange;
	}

	public float getMinAttackRange() {
		return this.minShootRange;
	}

	/**
	 * Calculates the initial pitch angle in degrees for the shooter to aim at the target. This
	 * allows the shooter to align its pitch angle to the trajectory of the projectile it will
	 * shoot.
	 *
	 * @param target The target on which the shooter will aim at.
	 * @param shouldClamp Whether to clamp the pitch angle to the rotation limits of the turret. If true, the pitch angle will be clamped to the rotation limits of the turret. If false, the pitch angle will not be clamped and may exceed the rotation limits of the turret.
	 *
	 * @return The pitch angle in degrees.
	 */
	public float getShootingPitch(LivingEntity target, boolean shouldClamp) {
		Vec3 velocity = this.mob
			.getProjectileVelocityData(target)
			.getDeltaMovement();

		float maxPitch = this.mob.getMaxHeadXRot();
		float minPitch = this.mob.getMinHeadXRot();

		float vx = Mth.sqrt((float) (velocity.x * velocity.x + velocity.z * velocity.z));
		float p = (float) MathUtil.radToDeg(-Math.atan2(velocity.y, vx));

		if (shouldClamp) {
			p = Mth.clamp(p, minPitch, maxPitch);
		}

		return p;
	}

	/**
	 * Calculates the initial yaw angle in degrees for the shooter to aim at the target. This
	 * allows the shooter to align its yaw angle to the trajectory of the projectile it will shoot.
	 *
	 * @param target The target on which the shooter will aim at.
	 * @param shouldClamp Whether to clamp the yaw angle to the rotation limits of the turret. If true, the pitch angle will be clamped to the rotation limits of the turret. If false, the yaw angle will not be clamped and may exceed the rotation limits of the turret.
	 *
	 * @return The yaw angle in degrees.
	 */
	public float getShootingYaw(LivingEntity target, boolean shouldClamp) {
		Vec3 velocity = this.mob
			.getProjectileVelocityData(target)
			.getDeltaMovement();

		float maxYaw = this.mob.getMaxHeadYRot();
		float minYaw = this.mob.getMinHeadYRot();

		float y = (float) Math.atan2(velocity.z, velocity.x);
		y *= (float) (180.0 / Math.PI);

		if (shouldClamp) {
			y = Mth.clamp(y, minYaw, maxYaw);
		}

		return y;
	}

	/**
	 * Checks whether the target is within the rotation limits of the turret.
	 *
	 * @param target The target to check.
	 * @return {@code true} if the target is within the rotation limits of the turret, {@code false} otherwise.
	 */
	public boolean isWithinRotationLimit(LivingEntity target) {
		float minPitch = -this.mob.getMaxHeadXRot();
		float maxPitch = -this.mob.getMinHeadXRot();
		float minYaw = -this.mob.getMaxHeadYRot();
		float maxYaw = -this.mob.getMinHeadYRot();

		float targetPitch = this.getShootingPitch(target, false);
		float targetYaw = this.getShootingYaw(target, false);

		boolean withinPitch = targetPitch <= maxPitch && targetPitch >= minPitch;
		boolean withinYaw = targetYaw <= maxYaw && targetYaw >= minYaw;

		return withinPitch && withinYaw;
	}

	public void setMaxIntervalTicks(int ticks) {
		this.maxIntervalTicks = ticks;

		if (ticks < minIntervalTicks) {
			this.setMinIntervalTicks(maxIntervalTicks);
		}
	}

	public int getMaxIntervalTicks() {
		return this.maxIntervalTicks;
	}

	public void setMinIntervalTicks(int ticks) {
		this.minIntervalTicks = ticks;

		if (ticks > maxIntervalTicks) {
			this.setMaxIntervalTicks(maxIntervalTicks);
		}
	}

	public int getMinIntervalTicks() {
		return this.minIntervalTicks;
	}

	/**
	 * Evaluates the custom {@link #additionalCondition} for the given target.
	 *
	 * @param target The target entity being evaluated.
	 *
	 * @return {@code true} if the additional condition passes (or none is set), {@code false} otherwise.
	 */
	public boolean passesAdditionalCondition(LivingEntity target) {
		return Boolean.TRUE.equals(this.additionalCondition.apply(this.mob, target));
	}

	/**
	 * Sets an additional condition that must pass right before the turret performs a ranged attack.
	 * Passing {@code null} resets the condition to always allow attacks.
	 *
	 * @param condition A {@link BiFunction} receiving the turret and target, returning {@code true} if the attack can proceed.
	 *
	 * @return This {@link ProjectileAttackGoal} instance for method chaining.
	 */
	public ProjectileAttackGoal setAdditionalCondition(@Nullable BiFunction<TurretEntity, LivingEntity, Boolean> condition) {
		this.additionalCondition = condition != null ? condition : (_, _) -> true;
		return this;
	}

	/**
	 * Sets a callback invoked when {@link #additionalCondition} fails at the moment the turret attempts to attack.
	 * Passing {@code null} resets the callback to a no-op.
	 *
	 * @param callback A {@link BiConsumer} receiving the turret and target.
	 *
	 * @return This {@link ProjectileAttackGoal} instance for method chaining.
	 */
	public ProjectileAttackGoal setOnFailedCondition(@Nullable BiConsumer<TurretEntity, LivingEntity> callback) {
		this.onFailedCondition = callback != null ? callback : (_, _) -> {};
		return this;
	}
}
