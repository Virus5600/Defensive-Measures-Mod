package com.virus5600.defensive_measures.item.turrets.tier_3.trebuchet_platform;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Rarity;

import com.virus5600.defensive_measures.entity.turrets.TurretEntity;
import com.virus5600.defensive_measures.entity.turrets.tier3.TrebuchetPlatformEntity;
import com.virus5600.defensive_measures.item.turrets.TurretItem;

import java.lang.reflect.Type;

/**
 * The item that spawns the {@link TrebuchetPlatformEntity Trebuchet Platform}.
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class TrebuchetPlatformItem extends TurretItem {
	public TrebuchetPlatformItem(EntityType<? extends Mob> type, Properties settings) {
		super(
			type,
			settings
				.stacksTo(16)
				.rarity(Rarity.EPIC)
		);
	}

	// //////////////// //
	// OVERRIDE METHODS //
	// //////////////// //

	@Override
	protected int getTurretTooltipWarnings() {
		return 1;
	}


	// //////////////// //
	// ABSTRACT METHODS //
	// //////////////// //

	@Override
	public float getTurretMaxHealth() {
		float maxHealth = 0;
		Type superClass = this.type.getClass().getGenericSuperclass();
		if (superClass instanceof TurretEntity) {
			maxHealth = ((TrebuchetPlatformEntity) superClass).getMaxHealth();
		}

		return maxHealth;
	}

	@Override
	protected String getTurretId() {
		return "trebuchet_platform";
	}
}
