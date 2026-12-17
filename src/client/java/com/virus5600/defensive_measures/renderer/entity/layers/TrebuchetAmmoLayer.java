package com.virus5600.defensive_measures.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

import com.virus5600.defensive_measures.model.entity.tier3.TrebuchetPlatformModel;
import com.virus5600.defensive_measures.renderer.entity.state.TrebuchetPlatformRenderState;

import org.jspecify.annotations.NonNull;

public class TrebuchetAmmoLayer extends RenderLayer<
	TrebuchetPlatformRenderState,
	TrebuchetPlatformModel
	> {

	public TrebuchetAmmoLayer(RenderLayerParent<TrebuchetPlatformRenderState, TrebuchetPlatformModel> renderer) {
		super(renderer);
	}

	// ABSTRACT METHODS //

	@Override
	public void submit(
		@NonNull PoseStack poseStack, @NonNull SubmitNodeCollector submitNodeCollector,
		int lightCoords, TrebuchetPlatformRenderState state,
		float yRot, float xRot
	) {
		if (state.blockAmmo.isEmpty() || !this.getParentModel().isBlockProjectileVisible()) {
			return;
		}

		poseStack.pushPose();

		this.getParentModel().translateToBlockProjectile(poseStack);

		poseStack.translate(0.0F, -0.1F / 16.0F, 1.0F / 16.0F);
		poseStack.scale(-0.125F, -0.125F, 0.125F);
		poseStack.rotateDegrees(Axis.XP, 180F);
		poseStack.translate(-0.5F, -0.5F, -0.5F);

		state.blockAmmo.submit(
			poseStack, submitNodeCollector,
			lightCoords, OverlayTexture.NO_OVERLAY,
			state.outlineColor
		);

		poseStack.popPose();
	}
}
