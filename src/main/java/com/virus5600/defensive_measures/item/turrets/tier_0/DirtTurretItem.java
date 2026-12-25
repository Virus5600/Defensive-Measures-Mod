package com.virus5600.defensive_measures.item.turrets.tier_0;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Rarity;

import com.virus5600.defensive_measures.entity.turrets.tier0.DirtTurretEntity;
import com.virus5600.defensive_measures.item.turrets.TurretItem;

/**
 * The item that spawns the {@link DirtTurretEntity}
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class DirtTurretItem extends TurretItem {
	public DirtTurretItem(EntityType<? extends Mob> type, Properties settings) {
		super(
			type,
			settings
				.stacksTo(16)
				.rarity(Rarity.COMMON)
		);
	}

	// //////////////// //
	// ABSTRACT METHODS //
	// //////////////// //

	@Override
	protected String getTurretId() {
		return "dirt_turret";
	}
}
