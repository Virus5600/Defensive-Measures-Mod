package com.virus5600.defensive_measures.entity.turrets.tier3;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import com.virus5600.defensive_measures._helper.RegistryHelper;
import com.virus5600.defensive_measures._util.MathUtil;
import com.virus5600.defensive_measures.configs.BlockProjectileConfigManager;
import com.virus5600.defensive_measures.configs.records.block.AttributeValues;
import com.virus5600.defensive_measures.configs.records.block.EntityBlockAttributeIndex;
import com.virus5600.defensive_measures.entity.ModEntities;
import com.virus5600.defensive_measures.entity.TurretMaterial;
import com.virus5600.defensive_measures.entity.ai.goal.ProjectileAttackGoal;
import com.virus5600.defensive_measures.entity.ai.goal.TargetOtherTeamGoal;
import com.virus5600.defensive_measures.entity.projectiles.BlockProjectileEntity;
import com.virus5600.defensive_measures.entity.turrets.TurretEntity;
import com.virus5600.defensive_measures.entity.turrets.interfaces.IndirectFireTurret;
import com.virus5600.defensive_measures.entity.turrets.interfaces.UsesBlockProjectile;
import com.virus5600.defensive_measures.item.ModItems;
import com.virus5600.defensive_measures.sound.ModSoundEvents;

import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the Trebuchet Platform entity.
 * <br><br>
 * A Trebuchet is a medieval siege engine that takes advantage of the gravity and how the uneven
 * loading of a lever can be used to launch projectiles over long distances, providing long-range
 * artillery support.
 * <br><br>
 * A trebuchet is typically used in siege warfare to break down the walls of a castle or fortress,
 * and can also be used to launch projectiles over walls to attack enemies inside. In this mod's
 * implementation, the trebuchet is placed on a platform that can be rotated to aim the trebuchet
 * in different directions, providing a wide range of attack angles. The trebuchet can also be
 * loaded with different types of blocks to create different types of projectiles, such as stone
 * blocks, TNT blocks, or even a specialized block called {@link ArrowClusterBlock Arrow Cluster Block},
 * which launches a cluster of arrows before dismantling itself into individual arrows once reaching
 * the <a href="https://www.merriam-webster.com/dictionary/apogee">apogee</a> of its trajectory,
 * allowing the arrows to rain down on enemies from above.
 * <hr/>
 * <b>Attributes:</b>
 * <ul>
 *     <li><b>Health:</b> 60</li>
 *     <li><b>Base Damage:</b> 10</li>
 *     <li><b>Base Pierce Level:</b> 1</li>
 *     <li><b>Attack Cooldown:</b> 15 seconds</li>
 *     <li><b>Attack Range:</b> 16-128 blocks</li>
 *     <li><b>X Firing Arc:</b> ±360°</li>
 *     <li><b>Y Firing Arc:</b> ±90°</li>
 *     <li><b>Armor:</b> 2</li>
 *     <li><b>Armor Toughness:</b> 2</li>
 * </ul>
 * <hr/>
 * This entity implements the {@link UsesBlockProjectile} interface, which means it can use blocks
 * as projectiles. In this case, it uses stone blocks as projectiles by default through the config
 * file under {@code data/dm/configs/block-projectiles.json@entities/dm:trebuchet_platform}. While
 * that is the default, it can be changed to use any other blocks by following the same format
 * dictated by the documentation under {@link BlockProjectileConfigManager}.
 *
 * @see TurretEntity
 * @see UsesBlockProjectile
 * @see BlockProjectileConfigManager
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class TrebuchetPlatformEntity extends TurretEntity implements UsesBlockProjectile, IndirectFireTurret {
	private static final EntityDimensions RAISED_DIMENSIONS = EntityDimensions.scalable(3.0F, 8.0F)
		.withEyeHeight(ModEntities.TREBUCHET_PLATFORM.getDimensions().eyeHeight());
	private static final EntityDataAccessor<ItemStack> CURRENT_AMMO;
	private static final EntityDataAccessor<Boolean> ARM_RAISED;
	/**
	 * Defines how many ticks the delay is before the swing could release its projectile. The
	 * delay is calculated as 8 ticks (0.4 seconds) based on the {@code TrebuchetPlatformAnimation#ANIM_TREBUCHET_PLATFORM_SHOOT}
	 * animation.
	 */
	private static final int SWING_RELEASE_DELAY = 8;
	/**
	 * Defines how many ticks the arm stays raised above the base 5-block height during the shoot
	 * animation (6.0 seconds = 120 ticks).
	 */
	private static final int ARM_RAISED_DURATION = 120;

	/**
	 * Defines how many seconds the dirt turret should wait before shooting again.
	 * The time is calculated in ticks and by default, it's 15 seconds <b>(20 ticks times 15 seconds)</b>.
	 */
	private static final int TOTAL_ATT_COOLDOWN = (int) (20.0 * 15);
	private static final Map<Offsets, List<Vec3>> OFFSETS;
	private static final Map<Item, SoundEvent> HEAL_SOUNDS;
	private static final double[] DAMAGE;
	private static final byte[] PIERCE_LEVELS;
	/**
	 * Contains all the items that can heal this entity.
	 */
	protected static final Map<Item, Float> healables;
	/**
	 * Contains all the items that can give effect to this entity
	 */
	protected static final Map<Item, List<Object[]>> effectSource;

	private Item currentAmmo = Items.STONE;
	private AttributeValues currentAmmoAttr = AttributeValues.DEFAULT;
	private int armRaisedTicks = 0;

	// //////////// //
	// CONSTRUCTORS //
	// //////////// //
	public TrebuchetPlatformEntity(EntityType<? extends Mob> entityType, Level world) {
		super(entityType, world, TurretMaterial.WOOD, ModEntities.BLOCK_PROJECTILE, ModItems.TREBUCHET_PLATFORM);

		this.addHealables(healables)
			.addEffectSource(effectSource)
			.setShootSound(ModSoundEvents.TURRET_TREBUCHET_PLATFORM_SHOOT);

		this.miscAnimStates.put("vibrate", new AnimationState());
	}

	// //////////// //
	// INITIALIZERS //
	// //////////// //

	@Override
	protected boolean targetPredicate(LivingEntity target, ServerLevel world) {
		return target instanceof Enemy;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.@NonNull Builder builder) {
		super.defineSynchedData(builder);

		if (this.currentAmmo == null) {
			this.currentAmmo = Items.STONE;
		}

		builder.define(CURRENT_AMMO, this.currentAmmo.getDefaultInstance());
		builder.define(ARM_RAISED, false);
	}

	@Override
	protected void registerGoals() {
		// Goal instances
		this.attackGoal = new ProjectileAttackGoal(this, 0, TOTAL_ATT_COOLDOWN, this.getMaxAttackRange(), this.getMinAttackRange());

		// Set the standard goals
		super.registerGoals();

		// Disables the rotation limit check for the attack goal, allowing the turret to target entities outside of its rotation limits.
		this.attackGoal.checkRotationLimit = false;
		// Requires 3 blocks of headroom above the 5-block base height before the arm can swing upright.
		this.attackGoal.setAdditionalCondition((_, _) -> this.hasHeadroom());
		this.attackGoal.setOnFailedCondition(this::onConditionFailed);
	}

	@Override
	protected NearestAttackableTargetGoal<?> getActiveTargetGoal() {
		return this.createIndirectTargetGoal(Mob.class, 10, this::targetPredicate);
	}

	@Override
	protected TargetOtherTeamGoal getActiveTargetOtherTeamGoal() {
		return new TargetOtherTeamGoal(this, false);
	}

	public static AttributeSupplier.Builder setAttributes() {
		TurretEntity.setTurretMaxHealth(60);
		TurretEntity.setTurretMaxRange(128 + ModEntities.TREBUCHET_PLATFORM.getDimensions().eyeHeight());

		return TurretEntity.setAttributes();
	}

	// /////////////// //
	// PROCESS METHODS //
	// /////////////// //

	private void onConditionFailed(TurretEntity turret, LivingEntity target) {
		this.armRaisedTicks = 0;
		this.setArmRaised(false);

		turret.level().broadcastEntityEvent(turret, EntityEvent.SHAKE);

		this.playSound(ModSoundEvents.TURRET_TREBUCHET_PLATFORM_FAIL);

		if (turret.level() instanceof ServerLevel serverLvl) {
			serverLvl.sendParticles(
				new BlockParticleOption(
					ParticleTypes.BLOCK_MARKER,
					Blocks.BARRIER.defaultBlockState()
				),
				this.getX(), this.getY() + 5.5, this.getZ(),
				1, 0, 0, 0, 0
			);
		}
	}

	@Override
	protected <P extends Projectile> void onProjectileCreateCallback(P projectile, boolean postCreation) {
		if (projectile instanceof BlockProjectileEntity bpe) {
			bpe.setBlockId(this.currentAmmo)
				.setAttributes(this.currentAmmoAttr);
		}
	}

	@Override
	public void performRangedAttack(@NonNull LivingEntity target, float pullProgress) {
		TurretProjectileVelocity velocityData = this.getProjectileVelocityData(target);

		super.shootAt(velocityData);
	}

	@Override
	public @NonNull InteractionResult mobInteract(Player player, @NonNull InteractionHand hand) {
		ItemStack usedItemStack = player.getItemInHand(hand);
		Item usedItem = usedItemStack.getItem();

		if (this.isHealableItem(usedItem)) {
			this.setHealSound(HEAL_SOUNDS.get(usedItem));
		}

		if (usedItem instanceof BlockItem && player.isCrouching()) {
			if (usedItem != this.getCurrentAmmo() && this.updateCurrentAmmo(usedItem)) {
				if (!player.isCreative()) {
					usedItemStack.setCount(usedItemStack.getCount() - 1);
				}
			}

			return InteractionResult.SUCCESS;
		}

		return super.mobInteract(player, hand);
	}

	@Override
	public void tick() {
		super.tick();

		if (this.level().isClientSide()) {
			this.updateAnimations();
		}
		else {
			boolean isAlive = this.isAlive();
			boolean isSettingUp = this.isSettingUp();
			boolean isTearingDown = this.isTearingDown();
			boolean hasAttGoal = this.attackGoal != null;
			boolean shouldSwing = hasAttGoal && this.attackGoal.getUpdateCountdownTicks() == SWING_RELEASE_DELAY;
			boolean hasTarget = this.getTarget() != null;

			if (!isAlive || isSettingUp || isTearingDown) {
				this.armRaisedTicks = 0;
				this.setArmRaised(false);
			}
			else {
				if (this.armRaisedTicks > 0 && --this.armRaisedTicks == 0) {
					this.setArmRaised(false);
				}

				if (hasTarget && shouldSwing && this.attackGoal.passesAdditionalCondition(this.getTarget())) {
					this.armRaisedTicks = ARM_RAISED_DURATION;
					this.setArmRaised(true);
					this.level().broadcastEntityEvent(this, EntityEvent.START_ATTACKING);
				}
			}
		}
	}

	@Override
	public void handleEntityEvent(@EntityEvent.Value byte id) {
		if (id == EntityEvent.START_ATTACKING) {
			if (!this.isSettingUp() && !this.isTearingDown()) {
				this.shootAnimationState.start(this.tickCount);
			}

			return;
		}
		else if (id == EntityEvent.SHAKE) {
			if (!this.isSettingUp() && !this.isTearingDown()) {
				AnimationState vibrateAnim = this.miscAnimStates.get("vibrate");
				if (vibrateAnim != null) {
					vibrateAnim.start(this.tickCount);
				}
			}

			return;
		}

		super.handleEntityEvent(id);
	}

	@Override
	protected void updateShootAnimationState() {
		// None since the shooting animation is triggered by the server through an entity event,
		// and not by the client.
	}

	@Override
	public void onSyncedDataUpdated(@NonNull EntityDataAccessor<?> data) {
		super.onSyncedDataUpdated(data);

		if (ARM_RAISED.equals(data)) {
			this.refreshDimensions();
		}
	}

	// /////////////////// //
	// GETTERS AND SETTERS //
	// /////////////////// //

	@Override
	public int getMaxHeadXRot() {
		return 0;
	}

	@Override @Nullable
	protected SoundEvent getHurtSound(@NonNull DamageSource source) {
		return ModSoundEvents.TURRET_TREBUCHET_PLATFORM_HURT;
	}

	@Override @Nullable
	protected SoundEvent getDeathSound() {
		return ModSoundEvents.TURRET_TREBUCHET_PLATFORM_DESTROYED;
	}

	@Override
	public ItemStack getEntityItem() {
		return new ItemStack(ModItems.TREBUCHET_PLATFORM);
	}

	@Override
	public SoundEvent getEntityRemoveSound() {
		return ModSoundEvents.TURRET_REMOVED_WOOD;
	}

	/**
	 * Sets the minimum attack range of the Trebuchet Platform to 16 blocks.
	 *
	 * @return the minimum attack range of the Trebuchet Platform, which is 16 blocks.
	 */
	@Override
	public float getMinAttackRange() {
		return 16;
	}

	@Override
	public @NonNull EntityDimensions getDefaultDimensions(@NonNull Pose pose) {
		return this.isArmRaised() ? RAISED_DIMENSIONS : super.getDefaultDimensions(pose);
	}

	public boolean isArmRaised() {
		return this.entityData.get(ARM_RAISED);
	}

	protected void setArmRaised(boolean raised) {
		if (this.isArmRaised() != raised) {
			this.entityData.set(ARM_RAISED, raised);
			this.refreshDimensions();
		}
	}

	public boolean hasHeadroom() {
		float baseHeight = this.getType().getDimensions().height();
		AABB raisedBox = RAISED_DIMENSIONS.makeBoundingBox(this.position());
		AABB headroomBox = new AABB(
			raisedBox.minX,
			this.getY() + baseHeight,
			raisedBox.minZ,
			raisedBox.maxX,
			raisedBox.maxY,
			raisedBox.maxZ
		).deflate(1.0E-5);

		return this.level().noBlockCollision(this, headroomBox);
	}

	// //////////////////////// //
	// ABSTRACT IMPLEMENTATIONS //
	// //////////////////////// //

	// TurretEntity //

	/**
	 * {@inheritDoc}
	 * @see {@code TrebuchetPlatformAnimation#ANIM_TREBUCHET_PLATFORM_DEATH}
	 */
	protected int getDeathAnimDuration() {
		return (int) (2.5F * 20);
	}

	protected List<Vec3> getTurretProjectileSpawn() {
		return OFFSETS.get(Offsets.SLING_RELEASE);
	}

	public TurretProjectileVelocity getProjectileVelocityData(LivingEntity target) {
		return TurretProjectileVelocity
			.init(this)
			.setParabolic(true)
			.setLaunchAngle(this.getLaunchAngle(target))
			.setVelocity(target)
			.setUncertainty(0.05f)
			;
	}

	public double getProjectileDamage() {
		this.updateCurrentAmmo(this.currentAmmo);

		return DAMAGE[this.getTrackedLevel() - 1] + this.currentAmmoAttr.damage();
	}

	public byte getProjectilePierceLevel() {
		this.updateCurrentAmmo(this.currentAmmo);

		return (byte) (PIERCE_LEVELS[this.getTrackedLevel() - 1] + this.currentAmmoAttr.piercing());
	}

	public int getTotalAttCooldown() {
		return TOTAL_ATT_COOLDOWN;
	}

	// //////////// //
	// OVERRIDABLES //
	// //////////// //

	@Override
	protected int getSetupAnimDuration() {
		return (int) (12F * 20);
	}

	@Override
	protected int getTeardownAnimDuration() {
		return (int) (12F * 20);
	}

	// ///////////////////////// //
	// INTERFACE IMPLEMENTATIONS //
	// ///////////////////////// //

	// UsesBlockProjectile //

	@Override
	public Item getCurrentAmmo() {
		return this.entityData
			.get(CURRENT_AMMO)
			.getItem();
	}

	@Override
	public boolean updateCurrentAmmo(Item item) {
		if (this.level().isClientSide() || this.isBlacklistedAmmo(item)) {
			return false;
		}

		EntityBlockAttributeIndex attrIndex = BlockProjectileConfigManager.getConfigForEntity(this.getType());
		AttributeValues ammoAttr = attrIndex.getBlockAttributes(RegistryHelper.getIdentifier(item).toString());

		if (this.currentAmmoAttr.equals(ammoAttr) && this.currentAmmo == item) {
			return false;
		}

		this.currentAmmo = item;
		this.entityData.set(CURRENT_AMMO, this.currentAmmo.getDefaultInstance());
		this.currentAmmoAttr = ammoAttr;

		return true;
	}

	@Override
	public TurretEntity getTurretEntity() {
		return this;
	}

	// IndirectFireTurret //

	@Override
	public double getProjectileGravity() {
		this.updateCurrentAmmo(this.currentAmmo);
		return this.currentAmmoAttr.gravity();
	}

	@Override
	public double getProjectileDrag() {
		this.updateCurrentAmmo(this.currentAmmo);
		return this.currentAmmoAttr.drag();
	}

	@Override
	public float getLaunchAngle(LivingEntity target) {
		float dist = (float) this.position().distanceTo(target.position());
		try {
			return (float) MathUtil.getArtilleryAngle(
				45, 75,
				this.getMinAttackRange(), this.getMaxAttackRange(),
				dist
			);
		} catch (IllegalArgumentException e) {
			return 45.0F;
		}
	}

	@Override
	public double getArcHitTolerance() {
		this.updateCurrentAmmo(this.currentAmmo);
		double minTolerance = this.getMinArcHitTolerance();

		if (this.currentAmmoAttr.explosive().enabled()) {
			return Math.max(minTolerance, this.currentAmmoAttr.explosive().effectiveRadius());
		}

		return minTolerance;
	}

	// /////////////////////////////// //
	// CUSTOM DATA READING AND WRITING //
	// /////////////////////////////// //

	@Override
	public void readAdditionalSaveData(@NonNull ValueInput view) {
		super.readAdditionalSaveData(view);

		view.read("current_ammo", ItemStack.CODEC)
			.ifPresent(stack -> this.updateCurrentAmmo(stack.getItem()));
	}

	@Override
	public void addAdditionalSaveData(@NonNull ValueOutput view) {
		super.addAdditionalSaveData(view);

		ItemStack currentAmmoStack = new ItemStack(this.currentAmmo);
		currentAmmoStack.setCount(1);

		view.store("current_ammo", ItemStack.CODEC, currentAmmoStack);
	}

	@Override
	public void copyDataToStack(ItemStack stack) {
		super.copyDataToStack(stack);

		CustomData data = stack.get(DataComponents.CUSTOM_DATA);

		if (data == null) {
			data = CustomData.EMPTY;
		}

		data = data.update((oldCompound) -> {
			oldCompound.putString("current_ammo", RegistryHelper.getIdentifier(this.currentAmmo).toString());
		});

		stack.set(DataComponents.CUSTOM_DATA, data);
	}

	// /////////////////// //
	// LOCAL CLASSES/ENUMS //
	// /////////////////// //

	public enum Offsets {
		SLING_RELEASE
	}

	// ///////////////// //
	// STATIC INITIALIZE //
	// ///////////////// //

	static {
		CURRENT_AMMO = SynchedEntityData.defineId(TrebuchetPlatformEntity.class, EntityDataSerializers.ITEM_STACK);
		ARM_RAISED = SynchedEntityData.defineId(TrebuchetPlatformEntity.class, EntityDataSerializers.BOOLEAN);

		DAMAGE = new double[] {
			10,
			15,
			25
		};

		PIERCE_LEVELS = new byte[] {
			1,
			1,
			2
		};

		OFFSETS = Map.of(
			Offsets.SLING_RELEASE, List.of(
				new Vec3(0, 8, -0.5)
			)
		);

		// HEAL SOUNDS
		HEAL_SOUNDS = new HashMap<>();
		HEAL_SOUNDS.put(Items.IRON_NUGGET, ModSoundEvents.TURRET_REPAIR_METAL);
		HEAL_SOUNDS.put(Items.IRON_INGOT, ModSoundEvents.TURRET_REPAIR_METAL);
		HEAL_SOUNDS.put(Items.STICK, ModSoundEvents.TURRET_REPAIR_WOOD);
		HEAL_SOUNDS.put(Items.STRING, ModSoundEvents.LEAD_TIED);

		final List<Item> WOODS = new ArrayList<>(TurretEntity.PLANKS.stream().toList());
		WOODS.addAll(TurretEntity.LOGS);
		WOODS.forEach(item -> HEAL_SOUNDS.put(item, ModSoundEvents.TURRET_REPAIR_WOOD));

		healables = new HashMap<>();
		healables.put(Items.IRON_NUGGET, 5.0f);
		healables.put(Items.IRON_INGOT, 10.0f);
		healables.put(Items.STICK, 1.0f);
		healables.put(Items.STRING, 1.0f);

		TurretEntity.PLANKS.forEach(item -> healables.put(item, 2.5f));
		TurretEntity.LOGS.forEach(item -> healables.put(item, 20.0f));

		effectSource = new HashMap<>();
		effectSource.put(Items.IRON_BLOCK, List.<Object[]>of(
			new Object[] {MobEffects.RESISTANCE, 30, 2}
		));
		TurretEntity.LOGS.forEach(item -> effectSource.put(
			item,
			List.<Object[]>of(new Object[] {MobEffects.ABSORPTION, 60, 0})
		));
	}
}
