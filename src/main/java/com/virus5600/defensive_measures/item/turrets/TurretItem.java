package com.virus5600.defensive_measures.item.turrets;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.locale.Language;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import com.virus5600.defensive_measures.entity.turrets.TurretEntity;
import com.virus5600.defensive_measures.entity.turrets.interfaces.UsesBlockProjectile;

import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * {@code TurretItem} is an abstract class that acts nearly akin
 * to {@link SpawnEggItem} but for turrets.
 * <br><br>
 * The purpose of this class is to provide a common base for all
 * placeable turret items, which are used to spawn turrets in the
 * world.
 * <br><br>
 * This class is abstract and should be extended by all turret items.
 * <br><br>
 * For creating a regular item, use {@link Item} instead.
 *
 * @see Item
 * @see SpawnEggItem
 * @see com.virus5600.defensive_measures.entity.ModEntities ModEntities
 *
 * @since 1.0.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public abstract class TurretItem extends Item {
	private static final Map<EntityType<? extends Mob>, TurretItem> TURRETS = new HashMap<>();

	protected final EntityType<? extends Mob> type;

	public TurretItem(EntityType<? extends Mob> type, Properties settings) {
		super(
			settings
				.spawnEgg(type)
		);

		this.type = type;
		TURRETS.put(type, this);
	}

	@NonNull
	public InteractionResult useOn(UseOnContext context) {
		Level world = context.getLevel();

		// If the world is not the Server world
		if (!(world instanceof ServerLevel)) {
			return InteractionResult.SUCCESS;
		} else {
			ItemStack itemStack = context.getItemInHand();
			BlockPos blockPos = context.getClickedPos();
			Direction direction = context.getClickedFace();
			BlockState blockState = world.getBlockState(blockPos);
			BlockPos blockPos2;

			if (blockState.getCollisionShape(world, blockPos).isEmpty()) {
				blockPos2 = blockPos;
			} else {
				blockPos2 = blockPos.relative(direction);
			}

			CustomData nbtComponent = itemStack.get(DataComponents.CUSTOM_DATA);
			CompoundTag nbt = nbtComponent != null ? nbtComponent.copyTag() : CustomData.EMPTY.copyTag();
			EntityType<?> entityType2 = this.getEntityType(nbt);
			Entity entity = entityType2.spawn(
				(ServerLevel) world,
				itemStack,
				context.getPlayer(),
				blockPos2,
				EntitySpawnReason.SPAWN_ITEM_USE,
				true,
				!Objects.equals(blockPos, blockPos2) && direction == Direction.UP
			);

			if (entity != null) {
				this.applyNbt((Mob) entity, nbt);

				itemStack.shrink(1);
				world.gameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, blockPos);
			}

			return InteractionResult.CONSUME;
		}
	}

	@NonNull
	public InteractionResult use(@NonNull Level world, Player user, @NonNull InteractionHand hand) {
		ItemStack itemStack = user.getItemInHand(hand);
        BlockHitResult hitResult = SpawnEggItem.getPlayerPOVHitResult(world, user, ClipContext.Fluid.SOURCE_ONLY);

        if (hitResult.getType() != HitResult.Type.BLOCK) {
            return InteractionResult.PASS;
        }
        if (!(world instanceof ServerLevel)) {
            return InteractionResult.SUCCESS;
        }

        BlockPos blockPos = hitResult.getBlockPos();

        if (!(world.getBlockState(blockPos).getBlock() instanceof LiquidBlock)) {
            return InteractionResult.PASS;
        }
        if (!world.mayInteract(user, blockPos) || !user.mayUseItemAt(blockPos, hitResult.getDirection(), itemStack)) {
            return InteractionResult.FAIL;
        }

		CustomData nbtComponent = itemStack.get(DataComponents.CUSTOM_DATA);
		CompoundTag nbt = nbtComponent != null ? nbtComponent.copyTag() : CustomData.EMPTY.copyTag();
		EntityType<?> entityType = this.getEntityType(nbt);
        Entity entity = entityType.spawn((ServerLevel)world, itemStack, user, blockPos, EntitySpawnReason.SPAWN_ITEM_USE, false, false);
        if (entity == null) {
            return InteractionResult.PASS;
        }
        if (!user.getAbilities().instabuild) {
            itemStack.shrink(1);
        }

        user.awardStat(Stats.ITEM_USED.get(this));
        world.gameEvent(user, GameEvent.ENTITY_PLACE, entity.getPositionCodec().getBase());

        return InteractionResult.CONSUME;
	}

	public boolean isOfSameEntityType(@Nullable CompoundTag nbt, EntityType<?> type) {
		return Objects.equals(this.getEntityType(nbt), type);
	}

	@Nullable
	public static TurretItem forEntity(@Nullable EntityType<?> type) {
		return TURRETS.get(type);
	}

	public static Iterable<TurretItem> getAll() {
		return TURRETS.values();
	}

	public EntityType<? extends Mob> getEntityType(@Nullable CompoundTag nbt) {
		if (nbt != null && nbt.contains("EntityTag")) {
			CompoundTag nbtCompound = nbt.getCompound("EntityTag")
				.orElse(null);

			if (nbtCompound != null && nbtCompound.contains("id")) {
				Optional<EntityType<? extends Mob>> entityType = Optional.of(this.type);

				return entityType.orElse(this.type);
			}
		}

		return this.type;
	}

	@Deprecated @Override
	public void appendHoverText(ItemStack stack, @NonNull TooltipContext context, @NonNull TooltipDisplay displayComponent, @NonNull Consumer<Component> textConsumer, @NonNull TooltipFlag type) {
		int maxHealth = (int) this.getTurretMaxHealth();
		int currentHealth = maxHealth;
		String ammoName = null;

		CustomData nbtComponent = stack.get(DataComponents.CUSTOM_DATA);
		CompoundTag nbt;
		if (nbtComponent != null) {
			nbt = nbtComponent.copyTag();

			if (nbt.contains("Health")) {
				currentHealth = (int) nbt.getFloatOr("Health", 0.0F);
			}

			if (nbt.contains("MaxHealth")) {
				maxHealth = (int) nbt.getFloatOr("MaxHealth", 0.0F);
			}

			if (nbt.contains("CurrentAmmo")) {
				Identifier ammoId = Identifier.tryParse(nbt.getString("CurrentAmmo").orElse(""));

				if (ammoId != null) {
					ammoName = BuiltInRegistries.ITEM.getOptional(ammoId)
						.map(item -> item.getName(new ItemStack(item)).getString())
						.orElse(null);
				}
			}
		}

		double healthPercent = ((double) currentHealth / (double) maxHealth) * 100;

		if (maxHealth != 0) {
			textConsumer.accept(
				Component.translatable(
					"itemTooltip.dm.generic.health",
					currentHealth, maxHealth, healthPercent
				).withStyle(ChatFormatting.RED)
			);
		}

		// TOOLTIP LINES - INFO
		for (int i = 1; i <= this.getTurretTooltipLines(); i++) {
			textConsumer.accept(
				Component.translatable("itemTooltip.dm." + this.getTurretId() + ".line" + i)
					.withStyle(ChatFormatting.GRAY)
			);
		}

		// TOOLTIP LINES - WARNINGS
		for (int i = 1; i <= this.getTurretTooltipWarnings(); i++) {
			String warnKey = "itemTooltip.dm." + this.getTurretId() + ".warn" + i;
			if (!Language.getInstance().has(warnKey)) {
				break;
			}

			MutableComponent warnComponent = Component.translatable(warnKey);
			if (warnComponent.getString().isEmpty()) {
				break;
			}
			else {
				textConsumer.accept(warnComponent.withStyle(ChatFormatting.RED));
			}
		}

		// If NBT has a "CurrentAmmo" tag, display it in the tooltip
		if (ammoName != null && !ammoName.isEmpty()) {
			textConsumer.accept(
				Component.translatable(
					"itemTooltip.dm.generic.ammo",
					ammoName
				).withStyle(ChatFormatting.AQUA)
			);
		}
	}

	/**
	 * Sets custom data from the NBT Compound to the entity, allowing the old turret data
	 * to carry over to the new one this item will spawn.
	 * When overriding this method, this method must be called within the override method
	 * so that the following data could be set properly:
	 * <ul>
	 *     <li>{@code TurretLevel}</li>
	 *     <li>{@code NoAI}</li>
	 *     <li>{@code Silent}</li>
	 *     <li>{@code NoGravity}</li>
	 *     <li>{@code Glowing}</li>
	 *     <li>{@code Invulnerable}</li>
	 *     <li>{@code Health}</li>
	 * </ul>
	 *
	 * @param entity {@link Mob} The entity to apply the NBT data to.
	 * @param nbt {@link CompoundTag} The NBT data to apply to the entity.
	 */
	protected void applyNbt(Mob entity, CompoundTag nbt) {
		if (nbt.contains("NoAI")) {
			entity.setNoAi(nbt.getBooleanOr("NoAI", false));
		}
		if (nbt.contains("Silent")) {
			entity.setSilent(nbt.getBooleanOr("Silent", false));
		}
		if (nbt.contains("NoGravity")) {
			entity.setNoGravity(nbt.getBooleanOr("NoGravity", false));
		}
		if (nbt.contains("Glowing")) {
			entity.setGlowingTag(nbt.getBooleanOr("Glowing", false));
		}
		if (nbt.contains("Invulnerable")) {
			entity.setPermanentlyInvulnerable(nbt.getBooleanOr("Invulnerable", false));
		}
		if (nbt.contains("MaxHealth")) {
			float maxHp = nbt.getFloatOr("MaxHealth", entity.getMaxHealth());
			AttributeInstance maxHealthAttr = entity.getAttribute(Attributes.MAX_HEALTH);

			if (maxHealthAttr != null) {
				maxHealthAttr.setBaseValue(maxHp);
			}
		}
		if (nbt.contains("Health")) {
			float max = entity.getMaxHealth();
			float hp = Math.min(nbt.getFloatOr("Health", max), max);
			entity.setHealth(hp);
		}
		if (nbt.contains("ActiveEffects")) {
			ListTag effectList = nbt.getList("ActiveEffects")
				.orElse(new ListTag());

			effectList.forEach(effect -> {
				// Guard against non-compound list elements
				if (!(effect instanceof CompoundTag effectNbt)) {
					return;
				}

				// Validate and parse the effect id
				String idString = effectNbt.getString("id").orElse(null);
				if (idString == null || idString.isEmpty()) {
					return;
				}

				Identifier effId;
				try {
					effId = Identifier.parse(idString);
				}
				// Skip invalid identifiers
				catch (IllegalArgumentException e) {
					return;
				}

				Holder<MobEffect> entry = entity.level()
					.registryAccess()
					.lookupOrThrow(Registries.MOB_EFFECT)
					.get(effId)
					.orElse(null);

				if (entry != null) {
					CompoundTag nbtCompound = effectNbt.getCompound("effect")
						.orElse(null);

					MobEffectInstance.CODEC
						.parse(NbtOps.INSTANCE, nbtCompound)
						.ifSuccess(entity::addEffect);
				}
			});

			// Sets the current ammo of the turret if it implements UsesBlockProjectile
			if (entity instanceof UsesBlockProjectile ubp) {
				nbt.getString("CurrentAmmo")
					.map(Identifier::tryParse)
					.flatMap(BuiltInRegistries.ITEM::getOptional)
					.ifPresent(ubp::updateCurrentAmmo);
			}
		}

		// Handling turret related stuff
		if (entity instanceof TurretEntity turretEntity) {
			if (nbt.contains("TurretLevel")) {
				turretEntity.setTrackedLevel(nbt.getIntOr("TurretLevel", 1));
			}
		}
	}

	// ////////////// //
	// CUSTOM METHODS //
	// ////////////// //

	/**
	 * Gets the number of lines to display in the turret tooltip. Default is 3.
	 *
	 * @return {@code int} The number of lines to display in the turret tooltip.
	 */
	protected int getTurretTooltipLines() {
		return 3;
	}

	/**
	 * Gets the number of warning lines to display in the turret tooltip. Default is 0.
	 *
	 * @return {@code int} The number of warning lines to display in the turret tooltip.
	 */
	protected int getTurretTooltipWarnings() {
		return 0;
	}

	/**
	 * Gets the maximum health of the turret. This is used to display the health in the tooltip.
	 *
	 * @return {@code float} The maximum health of the turret.
	 */
	protected float getTurretMaxHealth() {
		if (DefaultAttributes.hasSupplier(this.type)) {
			return (float) DefaultAttributes.getSupplier(this.type)
				.getBaseValue(Attributes.MAX_HEALTH);
		}

		return 0.0F;
	}

	// //////////////// //
	// ABSTRACT METHODS //
	// //////////////// //

	/**
	 * Gets the turret ID of the turret. This is used in tandem with getting the
	 * turret's tooltip lines to display the correct tooltip for the turret.
	 *
	 * @return {@code String} The turret ID of the turret.
	 */
	protected abstract String getTurretId();
}
