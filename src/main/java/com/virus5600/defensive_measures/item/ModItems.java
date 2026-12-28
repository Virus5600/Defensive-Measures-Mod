package com.virus5600.defensive_measures.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;

import com.virus5600.defensive_measures.DefensiveMeasures;
import com.virus5600.defensive_measures._helper.RegistryHelper;
import com.virus5600.defensive_measures.block.ModBlocks;
import com.virus5600.defensive_measures.entity.ModEntities;
import com.virus5600.defensive_measures.item.component.ModDataComponents;
import com.virus5600.defensive_measures.item.equipments.tier1.*;
import com.virus5600.defensive_measures.item.equipments.tier2.*;
import com.virus5600.defensive_measures.item.misc.tier3.*;
import com.virus5600.defensive_measures.item.turrets.TurretItem;
import com.virus5600.defensive_measures.item.turrets.tier_0.*;
import com.virus5600.defensive_measures.item.turrets.tier_1.ballista.*;
import com.virus5600.defensive_measures.item.turrets.tier_1.cannon.*;
import com.virus5600.defensive_measures.item.turrets.tier_1.mg_turret.*;
import com.virus5600.defensive_measures.item.turrets.tier_2.aa_turret.*;
import com.virus5600.defensive_measures.item.turrets.tier_2.flame_turret.*;
import com.virus5600.defensive_measures.item.turrets.tier_2.missile_turret.*;
import com.virus5600.defensive_measures.item.turrets.tier_3.trebuchet_platform.*;

import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * A class that contains all the items in the mod.
 * <br><br>
 * This class is used to register all the items in the mod, from turrets, to equipments, to traps, block items,
 * ingredients, etc. This class is also used to register the items to their respective item groups to categorize
 * them in the creative inventory.
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class ModItems {
	// VANILLA GROUPS
	public final static Item[] BUILDING_BLOCK_ITEMS;
	public final static Item[] FUNCTIONAL_ITEMS;
	public final static Item[] INGREDIENT_ITEMS;

	// MODDED GROUPS
	public final static Item[] DM_ITEMS;
	public final static Item[] DM_EQUIPMENTS;
	public final static Item[] DM_TRAPS;
	public final static Item[] DM_TURRETS;

	// /////// //
	// TURRETS //
	// /////// //

	// CANNON
	public final static Item CANNON_TURRET = registerItem("cannon_turret", ModEntities.CANNON_TURRET, CannonTurretItem::new);
	public final static Item CANNON_BASE = registerItem("cannon_base", CannonBaseItem::new);
	public final static Item CANNON_HEAD = registerItem("cannon_head", CannonHeadItem::new);
	public final static Item CANNON_STAND = registerItem("cannon_stand", CannonStandItem::new);
	public final static Item UNFINISHED_CANNON_HEAD = registerItem("unfinished_cannon_head", UnfinishedCannonHeadItem::new);

	// BALLISTA
	public final static Item BALLISTA_TURRET = registerItem("ballista", ModEntities.BALLISTA_TURRET, BallistaTurretItem::new);
	public final static Item BOLT_HEAD = registerItem(ModBlocks.BOLT_HEAD);
	public final static Item BALLISTA_BOLT = registerItem("ballista_bolt", BallistaBoltItem::new);
	public final static Item BALLISTA_BASE = registerItem("ballista_base", BallistaBaseItem::new);
	public final static Item BALLISTA_BASE_WITH_STAND = registerItem("ballista_base_with_stand", BallistaBaseWithStandItem::new);
	public final static Item BALLISTA_BOW = registerItem("ballista_bow", BallistaBowItem::new);

	// MACHINE GUN
	public final static Item MG_TURRET = registerItem("mg_turret", ModEntities.MG_TURRET, MGTurretItem::new);
	public final static Item MG_AMMO_CASE = registerItem("mg_ammo_case", MGAmmoCaseItem::new);
	public final static Item MG_AMMO_ROUNDS = registerItem("mg_ammo_rounds", MGAmmoRoundsItem::new);
	public final static Item MG_BASE = registerItem("mg_base", MGBaseItem::new);
	public final static Item MG_HEAD = registerItem("mg_head", MGHeadItem::new);
	public final static Item MG_STAND = registerItem("mg_stand", MGStandItem::new);

	// AA TURRET
	public final static Item AA_TURRET = registerItem("aa_turret", ModEntities.AA_TURRET, AATurretItem::new);
	public final static Item AA_TURRET_BASE = registerItem("aa_turret_base", AABaseItem::new);
	public final static Item AA_TURRET_TRAVERSE_PLATFORM = registerItem("aa_turret_traverse_platform", AATraversePlatformItem::new);
	public final static Item AA_TURRET_GUN_BARREL = registerItem("aa_turret_gun_barrel", AAGunBarrelItem::new);

	// FLAME TURRET
	public final static Item FLAME_TURRET = registerItem("flame_turret", ModEntities.FLAME_TURRET, FlameTurretItem::new);
	public final static Item FLAME_TURRET_BASE = registerItem("flame_turret_base", FlameBaseItem::new);
	public final static Item FLAME_TURRET_HEAD = registerItem("flame_turret_head", FlameHeadItem::new);
	public final static Item FLAME_TURRET_NOZZLE = registerItem("flame_turret_nozzle", FlameNozzleItem::new);

	// MISSILE TURRET
	public final static Item MISSILE_TURRET = registerItem("missile_turret", ModEntities.MISSILE_TURRET, MissileTurretItem::new);
	public final static Item MISSILE_TURRET_BASE = registerItem("missile_turret_base", MissileBaseItem::new);
	public final static Item MISSILE_TURRET_COLUMN = registerItem("missile_turret_column", MissileColumnItem::new);
	public final static Item MISSILE_TURRET_BATTERY = registerItem("missile_turret_battery", MissileBatteryItem::new);
	public final static Item MISSILE_TURRET_RADAR = registerItem("missile_turret_radar", MissileRadarItem::new);

	// TIER 0 TURRET
	public final static Item PELLET_TURRET = registerItem("pellet_turret", ModEntities.PELLET_TURRET, PelletTurretItem::new);
	public final static Item DIRT_TURRET = registerItem("dirt_turret", ModEntities.DIRT_TURRET, DirtTurretItem::new);

	// TREBUCHET PLATFORM
	public final static Item TREBUCHET_PLATFORM = registerItem("trebuchet_platform", ModEntities.TREBUCHET_PLATFORM, TrebuchetPlatformItem::new);
	public final static Item TREBUCHET_PLATFORM_BASE = registerItem("trebuchet_platform_base", TrebuchetPlatformBaseItem::new);
	public final static Item TREBUCHET_PLATFORM_VERTICAL_FRAME = registerItem("trebuchet_platform_vertical_frame", TrebuchetPlatformVerticalFrameItem::new);
	public final static Item TREBUCHET_PLATFORM_AXEL = registerItem("trebuchet_platform_axel", TrebuchetPlatformAxelItem::new);

	// ////////// //
	// EQUIPMENTS //
	// ////////// //

	// v1.0.0-beta //

	// TURRET REMOVER
	public final static Item TURRET_REMOVER = registerToolItem("turret_remover", (settings) -> new TurretRemoverItem(ModToolMaterials.TURRET_REMOVER, 0.0f, 0.0f, settings));

	// v1.2.0-beta //

	// METAL DETECTORS
	public final static Item IRON_METAL_DETECTOR = registerToolItem("iron_metal_detector", (settings) -> new MetalDetectorItem(ModToolMaterials.IRON_METAL_DETECTOR, 0.0f, 0.0f, settings.component(ModDataComponents.DETECTION_RANGE, 4)));
	public final static Item NETHERITE_METAL_DETECTOR = registerToolItem("netherite_metal_detector", (settings) -> new MetalDetectorItem(ModToolMaterials.NETHERITE_METAL_DETECTOR, 0.0f, 0.0f, settings.component(ModDataComponents.DETECTION_RANGE, 7)));

	// ////// //
	// BLOCKS //
	// ////// //

	// v1.1.0-beta //

	// TURRET ASSEMBLY STATION
	public final static Item TURRET_ASSEMBLY_STATION = registerItem(ModBlocks.TURRET_ASSEMBLY_STATION, new Properties().rarity(Rarity.UNCOMMON));
	public final static Item ELECTRIC_FENCE = registerItem(ModBlocks.ELECTRIC_FENCE, new Properties().rarity(Rarity.UNCOMMON));

	// v1.2.0-beta //

	// WORKSHOP
	public final static Item WORKSHOP = registerItem(ModBlocks.WORKSHOP, new Properties().rarity(Rarity.RARE));

	// FABRICATION MATRIX
	public final static Item FABRICATION_MATRIX = registerItem(ModBlocks.FABRICATION_MATRIX, new Properties().rarity(Rarity.EPIC));

	// LANDMINES
	// AP Mines
	public final static Item M14_ANTI_PERSONNEL_MINE = registerItem(ModBlocks.ANTI_PERSONNEL_MINE_M14, new Properties().rarity(Rarity.RARE));
	// AT Mines
	public final static Item HAWKINS_ANTI_TANK_MINE = registerItem(ModBlocks.ANTI_TANK_MINE_HAWKINS, AntiTankMineHawkinsItem::new);

	// REGULAR BLOCKS
	public final static Item STEEL_BLOCK = registerItem(ModBlocks.STEEL_BLOCK);

	// //// //
	// MISC //
	// //// //

	// v1.2.0-beta //

	public final static Item GEAR = registerItem("gear", GearItem::new);
	public final static Item STEEL_INGOT = registerItem("steel_ingot");
	public final static Item STEEL_DROP = registerItem("steel_drop");

	// //////////////////////// //
	// REGISTRY RELATED METHODS //
	// //////////////////////// //

	/**
	 * Registers a turret item which spawns a turret entity.
	 * @param name The name of the item. (e.g. {@code "cannon_turret"})
	 * @param entityType The entity type of the turret. (e.g. {@code ModEntities.CANNON_TURRET})
	 * @param factory The factory method to create the turret item. Usually a lambda expression like {@code CannonTurretItem::new}.
	 * @return The registered item.
	 */
	private static Item registerItem(String name, EntityType<? extends Mob> entityType, TurretItemFactory<? extends TurretItem> factory) {
		return registerItem(name, entityType, factory, new Properties());
	}

	/**
	 * Registers a turret item which spawns a turret entity.
	 *
	 * @param name       The name of the item. (e.g. "cannon_turret")
	 * @param entityType The entity type of the turret. (e.g. {@code ModEntities.CANNON_TURRET})
	 * @param factory    The factory method to create the turret item. Usually a lambda expression like {@code CannonTurretItem::new}.
	 * @param settings   The properties to apply to the item.
	 *
	 * @return The registered item.
	 */
	private static Item registerItem(String name, EntityType<? extends Mob> entityType, TurretItemFactory<? extends TurretItem> factory, Properties settings) {
		return RegistryHelper.registerItem(
			name,
			(properties) -> factory.create(entityType, properties),
			settings
		);
	}

	/**
	 * Registers a tool item such as shovels and weapons.
	 *
	 * @param name The name of the item. (e.g. "turret_remover")
	 * @param factory The factory method to create the item. Usually a lambda expression like {@code (Function) ((settings) -> new TurretRemoverItem(settings, ...))}.
	 *
	 * @return The registered item.
	 */
	private static Item registerToolItem(String name, Function<Item.Properties, Item> factory) {
		return RegistryHelper.registerItem(
			name,
			factory
		);
	}

	/**
	 * Registers a normal item such as ingredients, etc.
	 * @param name The name of the item. (e.g. "cannon_base")
	 * @param factory The factory method to create the item. Usually a lambda expression like {@code CannonBaseItem::new}.
	 * @return The registered item.
	 */
	private static Item registerItem(String name, ItemFactory<? extends Item> factory) {
		return registerItem(name, factory, new Properties());
	}

	/**
	 * Registers a normal item such as ingredients, etc.
	 *
	 * @param name The name of the item. (e.g. "cannon_base")
	 * @param factory The factory method to create the item. Usually a lambda expression like {@code CannonBaseItem::new}.
	 * @param settings The properties to apply to the item.
	 *
	 * @return The registered item.
	 */
	private static Item registerItem(String name, ItemFactory<? extends Item> factory, Properties settings) {
		return RegistryHelper.registerItem(
			name,
			factory::create,
			settings
		);
	}

	/**
	 * Registers a normal item such as ingredients, etc.
	 *
	 * @param name The name of the item. (e.g. {@code "cannon_base"})
	 *
	 * @return The registered item.
	 */
	private static Item registerItem(String name) {
		return registerItem(name, Item::new, new Properties());
	}

	/**
	 * Registers a block item.
	 * @param block The block to register as an item.
	 * @return The registered item.
	 */
	private static Item registerItem(Block block) {
		return RegistryHelper.registerItem(block);
	}

	/**
	 * Registers a block item.
	 * @param block The block to register as an item.
	 * @param props The properties of the item.
	 * @return The registered item.
	 */
	private static Item registerItem(Block block, Properties props) {
		return RegistryHelper.registerItem(block, props);
	}

	/**
	 * Registers a block item using a custom {@link net.minecraft.world.item.BlockItem BlockItem}
	 * class.
	 *
	 * @param block   The block to register as an item.
	 * @param factory The factory method to create the item. Usually a lambda expression like {@code (block1, settings) -> new CustomBlockItem(block1, settings)}.
	 *
	 * @return The registered item.
	 */
	private static Item registerItem(Block block, BiFunction<Block, Properties, Item> factory) {
		return RegistryHelper.registerItem(block, factory);
	}

	public static void init() {
		ModDataComponents.init();
		DefensiveMeasures.LOGGER.info("REGISTERING ITEMS TO ITEM GROUPS...");

		// VANILLA REGISTRATION //

		Arrays.stream(BUILDING_BLOCK_ITEMS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(
				(output) -> output.accept(item)
			)
		);

		Arrays.stream(FUNCTIONAL_ITEMS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(
				(output) -> output.accept(item)
			)
		);

		Arrays.stream(INGREDIENT_ITEMS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(
				(output) -> output.accept(item)
			)
		);

		// MODDED REGISTRATION //

		Arrays.stream(DM_ITEMS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(ModItemGroups.DMI_KEY).register(
				(output) -> output.accept(item)
			)
		);

		Arrays.stream(DM_EQUIPMENTS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(ModItemGroups.DME_KEY).register(
				(output) -> output.accept(item)
			)
		);

		Arrays.stream(DM_TRAPS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(ModItemGroups.DMTR_KEY).register(
				(output) -> output.accept(item)
			)
		);

		Arrays.stream(DM_TURRETS).iterator().forEachRemaining(
			(item) -> CreativeModeTabEvents.modifyOutputEvent(ModItemGroups.DMTT_KEY).register(
				(output) -> output.accept(item)
			)
		);
	}

	private interface TurretItemFactory<T extends TurretItem> {
		T create(EntityType<? extends Mob> entityType, Properties settings);
	}

	private interface ItemFactory<T extends Item> {
		T create(Properties settings);
	}

	static {
		// VANILLA CATEGORIES //

		BUILDING_BLOCK_ITEMS = new Item[] {
			STEEL_BLOCK,
		};

		FUNCTIONAL_ITEMS = new Item[] {
			TURRET_ASSEMBLY_STATION,
			WORKSHOP,
			FABRICATION_MATRIX,
		};

		INGREDIENT_ITEMS = new Item[] {
			STEEL_INGOT,
			STEEL_DROP,
		};

		// MODDED CATEGORIES //

		DM_ITEMS = new Item[] {
			// CANNON
			CANNON_BASE,
			CANNON_HEAD,
			CANNON_STAND,
			UNFINISHED_CANNON_HEAD,

			// BALLISTA
			BALLISTA_BOLT,
			BALLISTA_BASE,
			BALLISTA_BASE_WITH_STAND,
			BALLISTA_BOW,

			// MACHINE GUN
			MG_AMMO_CASE,
			MG_AMMO_ROUNDS,
			MG_BASE,
			MG_HEAD,
			MG_STAND,

			// AA TURRET
			AA_TURRET_BASE,
			AA_TURRET_TRAVERSE_PLATFORM,
			AA_TURRET_GUN_BARREL,

			// FLAME TURRET
			FLAME_TURRET_BASE,
			FLAME_TURRET_HEAD,
			FLAME_TURRET_NOZZLE,

			// MISSILE TURRET
			MISSILE_TURRET_BASE,
			MISSILE_TURRET_COLUMN,
			MISSILE_TURRET_BATTERY,
			MISSILE_TURRET_RADAR,

			// TREBUCHET PLATFORM
			TREBUCHET_PLATFORM_BASE,
			TREBUCHET_PLATFORM_VERTICAL_FRAME,
			TREBUCHET_PLATFORM_AXEL,

			// MISC
			GEAR,
		};

		DM_EQUIPMENTS = new Item[] {
			TURRET_REMOVER,
			IRON_METAL_DETECTOR,
			NETHERITE_METAL_DETECTOR,
		};

		DM_TRAPS = new Item[] {
			BOLT_HEAD,
			ELECTRIC_FENCE,

			M14_ANTI_PERSONNEL_MINE,
			HAWKINS_ANTI_TANK_MINE,
		};

		DM_TURRETS = new Item[] {
			// TIER 0
			PELLET_TURRET,
			DIRT_TURRET,

			// TIER 1
			CANNON_TURRET,
			BALLISTA_TURRET,
			MG_TURRET,

			// TIER 2
			AA_TURRET,
			FLAME_TURRET,
			MISSILE_TURRET,

			// TIER 3
			TREBUCHET_PLATFORM,
		};
	}
}
