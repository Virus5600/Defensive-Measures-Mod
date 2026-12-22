package com.virus5600.defensive_measures.item.turrets.tier_1.cannon;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Rarity;

import com.virus5600.defensive_measures.entity.turrets.TurretEntity;
import com.virus5600.defensive_measures.entity.turrets.tier1.CannonTurretEntity;
import com.virus5600.defensive_measures.item.turrets.TurretItem;

import java.lang.reflect.Type;

/**
 * The item that spawns the {@link CannonTurretEntity Cannon Turret}.
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class CannonTurretItem extends TurretItem {
	public CannonTurretItem(EntityType<? extends Mob> type, Properties settings) {
		super(
			type,
			settings
				.stacksTo(16)
				.rarity(Rarity.UNCOMMON)
		);
	}

	// //////////////// //
	// ABSTRACT METHODS //
	// //////////////// //

	@Override
	public float getTurretMaxHealth() {
		float maxHealth = 0;
		Type superClass = this.type.getClass().getGenericSuperclass();
		if (superClass instanceof TurretEntity) {
			maxHealth = ((CannonTurretEntity) superClass).getMaxHealth();
		}

		return maxHealth;
	}

	@Override
	protected String getTurretId() {
		return "cannon_turret";
	}
}
