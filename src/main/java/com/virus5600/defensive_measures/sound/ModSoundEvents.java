package com.virus5600.defensive_measures.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

import com.virus5600.defensive_measures.DefensiveMeasures;

import org.jetbrains.annotations.NotNull;

/**
 * Class that holds all the sound events for the mod. This is used to
 * register the sound events that will be used by the mod.
 * <br><br>
 * The custom sounds themselves are registered and stored in this
 * class as static final fields. The sound events are registered
 * in the {@link #registerSoundEvent(String)} method.
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class ModSoundEvents extends SoundEvents {

	// V1.0.0-beta
	public final static SoundEvent TURRET_REMOVED_METAL = ModSoundEvents.registerSoundEvent("turret.remove.metal");
	public final static SoundEvent TURRET_REMOVED_WOOD = ModSoundEvents.registerSoundEvent("turret.remove.wood");
	public final static SoundEvent TURRET_REPAIR_METAL = ModSoundEvents.registerSoundEvent("turret.repair.metal");
	public final static SoundEvent TURRET_REPAIR_WOOD = ModSoundEvents.registerSoundEvent("turret.repair.wood");
	public final static SoundEvent TURRET_REPAIR_BOW = ModSoundEvents.registerSoundEvent("turret.repair.bow");
	public final static SoundEvent TURRET_HURT_METAL = ModSoundEvents.registerSoundEvent("turret.hurt.metal");
	public final static SoundEvent TURRET_HURT_WOOD = ModSoundEvents.registerSoundEvent("turret.hurt.wood");

	// CANNON
	public final static SoundEvent TURRET_CANNON_HURT = ModSoundEvents.registerSoundEvent("turret.cannon.hurt");
	public final static SoundEvent TURRET_CANNON_DESTROYED = ModSoundEvents.registerSoundEvent("turret.cannon.destroyed");
	public final static SoundEvent TURRET_CANNON_SHOOT = ModSoundEvents.registerSoundEvent("turret.cannon.shoot");
	// BALLISTA
	public final static SoundEvent TURRET_BALLISTA_HURT = ModSoundEvents.registerSoundEvent("turret.ballista.hurt");
	public final static SoundEvent TURRET_BALLISTA_DESTROYED = ModSoundEvents.registerSoundEvent("turret.ballista.destroyed");
	public final static SoundEvent TURRET_BALLISTA_SHOOT = ModSoundEvents.registerSoundEvent("turret.ballista.shoot");
	// MG TURRET
	public final static SoundEvent TURRET_MG_HURT = ModSoundEvents.registerSoundEvent("turret.mg_turret.hurt");
	public final static SoundEvent TURRET_MG_DESTROYED = ModSoundEvents.registerSoundEvent("turret.mg_turret.destroyed");
	public final static SoundEvent TURRET_MG_SHOOT = ModSoundEvents.registerSoundEvent("turret.mg_turret.shoot");

	// v1.0.1-beta
	public static final SoundEvent BULLET_IMPACT_DEFAULT = ModSoundEvents.registerSoundEvent("generic.impact.bullet.default");
	public static final SoundEvent BULLET_IMPACT_FLESH = ModSoundEvents.registerSoundEvent("generic.impact.bullet.flesh");
	public static final SoundEvent BULLET_IMPACT_GLASS = ModSoundEvents.registerSoundEvent("generic.impact.bullet.glass");
	public static final SoundEvent BULLET_IMPACT_GRAINY = ModSoundEvents.registerSoundEvent("generic.impact.bullet.grainy");
	public static final SoundEvent BULLET_IMPACT_METAL = ModSoundEvents.registerSoundEvent("generic.impact.bullet.metal");
	public static final SoundEvent BULLET_IMPACT_STONE = ModSoundEvents.registerSoundEvent("generic.impact.bullet.stone");
	public static final SoundEvent BULLET_IMPACT_WOOD = ModSoundEvents.registerSoundEvent("generic.impact.bullet.wood");

	// v1.1.0-beta

	// ANTI-AIR TURRET
	public static final SoundEvent TURRET_ANTI_AIR_HURT = ModSoundEvents.registerSoundEvent("turret.aa_turret.hurt");
	public static final SoundEvent TURRET_ANTI_AIR_DESTROYED = ModSoundEvents.registerSoundEvent("turret.aa_turret.destroyed");
	public static final SoundEvent TURRET_ANTI_AIR_SHOOT = ModSoundEvents.registerSoundEvent("turret.aa_turret.shoot");

	// FLAME TURRET
	public static final SoundEvent TURRET_FLAME_HURT = ModSoundEvents.registerSoundEvent("turret.flame_turret.hurt");
	public static final SoundEvent TURRET_FLAME_DESTROYED = ModSoundEvents.registerSoundEvent("turret.flame_turret.destroyed");
	public static final SoundEvent TURRET_FLAME_SHOOT_START = ModSoundEvents.registerSoundEvent("turret.flame_turret.shoot.start");
	public static final SoundEvent TURRET_FLAME_SHOOT_LOOP = ModSoundEvents.registerSoundEvent("turret.flame_turret.shoot.loop");
	public static final SoundEvent TURRET_FLAME_SHOOT_END = ModSoundEvents.registerSoundEvent("turret.flame_turret.shoot.end");

	// MISSILE TURRET
	public static final SoundEvent TURRET_MISSILE_HURT = ModSoundEvents.registerSoundEvent("turret.missile_turret.hurt");
	public static final SoundEvent TURRET_MISSILE_DESTROYED = ModSoundEvents.registerSoundEvent("turret.missile_turret.destroyed");
	public static final SoundEvent TURRET_MISSILE_SHOOT = ModSoundEvents.registerSoundEvent("turret.missile_turret.shoot");

	public static final SoundEvent ROCKET_ENGINE_LOOP = ModSoundEvents.registerSoundEvent("generic.rocket.engine.loop");
	public static final SoundEvent ROCKET_EXPLOSION = ModSoundEvents.registerSoundEvent("generic.rocket.explode");

	// v1.2.0-beta
	public final static SoundEvent TURRET_REPAIR_LEATHER = ModSoundEvents.registerSoundEvent("turret.repair.leather");
	public final static SoundEvent FLINT_PELLET_DEFAULT = ModSoundEvents.registerSoundEvent("generic.impact.flint_pellet.default");
	public final static SoundEvent TURRET_REPAIR_DIRT = ModSoundEvents.registerSoundEvent("turret.repair.dirt");
	public final static SoundEvent TURRET_REMOVED_DIRT = ModSoundEvents.registerSoundEvent("turret.remove.dirt");

	// PELLET TURRET
	public static final SoundEvent TURRET_PELLET_HURT = ModSoundEvents.registerSoundEvent("turret.pellet_turret.hurt");
	public static final SoundEvent TURRET_PELLET_DESTROYED = ModSoundEvents.registerSoundEvent("turret.pellet_turret.destroyed");
	public static final SoundEvent TURRET_PELLET_SHOOT = ModSoundEvents.registerSoundEvent("turret.pellet_turret.shoot");

	// DIRT TURRET
	public static final SoundEvent TURRET_DIRT_HURT = ModSoundEvents.registerSoundEvent("turret.dirt_turret.hurt");
	public static final SoundEvent TURRET_DIRT_DESTROYED = ModSoundEvents.registerSoundEvent("turret.dirt_turret.destroyed");
	public static final SoundEvent TURRET_DIRT_SHOOT = ModSoundEvents.registerSoundEvent("turret.dirt_turret.shoot");

	// TREBUCHET PLATFORM
	public static final SoundEvent TURRET_TREBUCHET_PLATFORM_HURT = ModSoundEvents.registerSoundEvent("turret.trebuchet_platform.hurt");
	public static final SoundEvent TURRET_TREBUCHET_PLATFORM_DESTROYED = ModSoundEvents.registerSoundEvent("turret.trebuchet_platform.destroyed");
	public static final SoundEvent TURRET_TREBUCHET_PLATFORM_SHOOT = ModSoundEvents.registerSoundEvent("turret.trebuchet_platform.shoot");
	public static final SoundEvent TURRET_TREBUCHET_PLATFORM_FAIL = ModSoundEvents.registerSoundEvent("turret.trebuchet_platform.fail");

	// ETC
	public static final SoundEvent BLOCK_LANDMINE_ARMED = ModSoundEvents.registerSoundEvent("block.landmine.armed");
	public static final SoundEvent BLOCK_LANDMINE_DISARMED = ModSoundEvents.registerSoundEvent("block.landmine.disarmed");

	public static final SoundEvent HAWKINS_ANTI_TANK_MINE_THROW = ModSoundEvents.registerSoundEvent("projectile.at_hawkins.throw");

	private static SoundEvent registerSoundEvent(final String soundID) {
		Identifier identifier = Identifier.fromNamespaceAndPath(DefensiveMeasures.MOD_ID, soundID);
		return Registry.register(
			BuiltInRegistries.SOUND_EVENT,
			identifier,
			SoundEvent.createVariableRangeEvent(identifier)
		);
	}

	public static Holder<SoundEvent> asRegistryEntry(@NotNull SoundEvent sound) {
		return BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound);
	}

	public static void init() {
		DefensiveMeasures.LOGGER.info("REGISTERING SOUND EVENTS FOR {}...", DefensiveMeasures.MOD_NAME);
	}
}
