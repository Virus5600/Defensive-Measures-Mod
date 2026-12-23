package com.virus5600.defensive_measures.entity.ai.goal;

import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.phys.AABB;

import com.virus5600.defensive_measures.entity.turrets.TurretEntity;
import com.virus5600.defensive_measures.entity.turrets.interfaces.IndirectFireTurret;

import org.jspecify.annotations.NonNull;

/**
 * A goal that targets entities that are not in the same team as the turret.
 * <br><br>
 * This is based originally on {@code TargetOtherTeamGoal} of the {@link net.minecraft.world.entity.monster.Shulker ShulkerEntity}
 * class. But since the original was not public, this implementation was created.
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class TargetOtherTeamGoal extends NearestAttackableTargetGoal<LivingEntity> {
	private final int arcRecheckInterval;
	private int arcRecheckTicks = 0;

	public TargetOtherTeamGoal(TurretEntity turret) {
		this(turret, true);
	}

	public TargetOtherTeamGoal(TurretEntity turret, boolean mustSee) {
		super(turret, LivingEntity.class, 10, mustSee, false, (entity, serverWorld) -> entity instanceof LivingEntity);

		if (!mustSee && turret instanceof IndirectFireTurret indirect) {
			this.targetConditions.ignoreLineOfSight();
			this.arcRecheckInterval = indirect.resolveArcRecheckInterval();
		}
		else {
			this.arcRecheckInterval = 0;
		}
	}

	public boolean canUse() {
		return this.mob.getTeam() != null && super.canUse();
	}

	@Override
	protected void findTarget() {
		if (!this.mustSee && this.mob instanceof IndirectFireTurret indirect) {
			ServerLevel level = getServerLevel(this.mob);
			double followDist = this.getFollowDistance();
			this.target = indirect.findNearestArcReachableTarget(
				level,
				this.targetType,
				this.getTargetSearchArea(followDist),
				this.targetConditions.range(followDist)
			);
			return;
		}

		super.findTarget();
	}

	@Override
	public void start() {
		this.arcRecheckTicks = 0;
		super.start();
	}

	@Override
	public boolean canContinueToUse() {
		if (!super.canContinueToUse()) {
			return false;
		}

		if (this.arcRecheckInterval >= IndirectFireTurret.MIN_ARC_RECHECK_TICKS
			&& this.mob instanceof IndirectFireTurret indirect
			&& ++this.arcRecheckTicks >= this.arcRecheckInterval
		) {
			this.arcRecheckTicks = 0;
			LivingEntity currentTarget = this.mob.getTarget();
			if (currentTarget == null || !indirect.canArcReach(currentTarget)) {
				return false;
			}
		}

		return true;
	}

	protected @NonNull AABB getTargetSearchArea(double distance) {
		if (!this.mustSee && this.mob instanceof IndirectFireTurret) {
			return super.getTargetSearchArea(distance);
		}

		Direction dir = Direction.DOWN;

		if (dir.getAxis() == Direction.Axis.X) {
			return this.mob.getBoundingBox().inflate(4.0, distance, distance);
		}

		return dir.getAxis() == Direction.Axis.Z
			? this.mob.getBoundingBox().inflate(distance, distance, 4.0)
			: this.mob.getBoundingBox().inflate(distance, 4.0, distance);

	}
}
