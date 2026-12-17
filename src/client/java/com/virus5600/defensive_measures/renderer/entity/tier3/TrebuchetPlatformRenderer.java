package com.virus5600.defensive_measures.renderer.entity.tier3;

import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import com.virus5600.defensive_measures.entity.turrets.tier3.TrebuchetPlatformEntity;
import com.virus5600.defensive_measures.model.ModEntityModels;
import com.virus5600.defensive_measures.model.entity.tier3.TrebuchetPlatformModel;
import com.virus5600.defensive_measures.renderer.entity.BaseTurretRenderer;
import com.virus5600.defensive_measures.renderer.entity.layers.TrebuchetAmmoLayer;
import com.virus5600.defensive_measures.renderer.entity.state.TrebuchetPlatformRenderState;

import org.jspecify.annotations.NonNull;

/**
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class TrebuchetPlatformRenderer extends BaseTurretRenderer<
	TrebuchetPlatformEntity,
	TrebuchetPlatformRenderState,
	TrebuchetPlatformModel
	> {

	private static final BlockDisplayContext BLOCK_DISPLAY_CONTEXT = BlockDisplayContext.create();

	private final BlockModelResolver blockModelResolver;

	public TrebuchetPlatformRenderer(EntityRendererProvider.Context ctx) {
		super(
			ctx,
			new TrebuchetPlatformModel(ctx.bakeLayer(ModEntityModels.TREBUCHET_PLATFORM)),
			TrebuchetPlatformRenderState::new
		);

		this.disableLookControlOnDeath();

		this.blockModelResolver = ctx.getBlockModelResolver();
		this.addLayer(new TrebuchetAmmoLayer(this));
	}

	@Override
	public void extractRenderState(@NonNull TrebuchetPlatformEntity turretEntity, @NonNull TrebuchetPlatformRenderState turretRenderState, float tickProgress) {
		super.extractRenderState(turretEntity, turretRenderState, tickProgress);

		Item ammo = turretEntity.getCurrentAmmo();
		if (ammo instanceof BlockItem blockItem) {
			this.blockModelResolver.update(
				turretRenderState.blockAmmo,
				blockItem.getBlock().defaultBlockState(),
				BLOCK_DISPLAY_CONTEXT
			);
		}
		else {
			turretRenderState.blockAmmo.clear();
		}

		// Check if other animations are running, and if so, stop the idle animation.
		if (
			turretRenderState.setupAnimationState.isStarted()
			|| turretRenderState.teardownAnimationState.isStarted()
			|| turretRenderState.shootAnimationState.isStarted()
			|| turretRenderState.deathAnimationState.isStarted()
		) {
			turretRenderState.idleAnimationState.stop();
		}
		else {
			// Keep the idle animation indefinitely to retain its shape.
			turretRenderState.idleAnimationState.ifStarted(
				state -> this.ifIdleStarted(state, turretEntity.tickCount)
			);
		}
	}

	private void ifIdleStarted(AnimationState state, int tickCount) {
		state.startIfStopped(tickCount);
	}
}
