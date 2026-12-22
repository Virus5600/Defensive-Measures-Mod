package com.virus5600.defensive_measures.item.turrets.tier_1.ballista;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CookingFuel;

import com.virus5600.defensive_measures.entity.turrets.TurretEntity;
import com.virus5600.defensive_measures.entity.turrets.tier1.BallistaTurretEntity;
import com.virus5600.defensive_measures.item.turrets.TurretItem;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

import java.lang.reflect.Type;

/**
 * The item that spawns the {@link BallistaTurretEntity Ballista Turret}.
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class BallistaTurretItem extends TurretItem {
	/**
	 * The {@link CookingFuel cooking fuel} for the Ballista Turret {@link Item item}.
	 * Serves as a fuel source for 2 minutes (2 minutes * 60 seconds per minute * 20 ticks per
	 * second) and has a default speed multiplier for cooking.
	 */
	public static final CookingFuel COOKING_FUEL = new CookingFuel(
		new ResolvableInt.Constant(2 * 60 * 20),
		ResolvableFloat.fromKey(ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)
	);

	public BallistaTurretItem(EntityType<? extends Mob> type, Properties settings) {
		super(
			type,
			settings
				.stacksTo(16)			// MAX STACK SIZE
				.rarity(Rarity.UNCOMMON)	// RARITY
				.component(DataComponents.COOKING_FUEL, COOKING_FUEL)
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
			maxHealth = ((BallistaTurretEntity) superClass).getMaxHealth();
		}

		return maxHealth;
	}

	@Override
	protected String getTurretId() {
		return "ballista";
	}
}
