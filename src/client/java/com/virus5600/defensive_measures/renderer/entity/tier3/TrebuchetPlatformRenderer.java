package com.virus5600.defensive_measures.renderer.entity.tier3;

import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.virus5600.defensive_measures.entity.turrets.tier3.TrebuchetPlatformEntity;
import com.virus5600.defensive_measures.model.ModEntityModels;
import com.virus5600.defensive_measures.model.entity.tier3.TrebuchetPlatformModel;
import com.virus5600.defensive_measures.renderer.entity.BaseTurretRenderer;
import com.virus5600.defensive_measures.renderer.entity.state.BaseTurretRenderState;

/**
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class TrebuchetPlatformRenderer extends BaseTurretRenderer<
	TrebuchetPlatformEntity,
	BaseTurretRenderState,
	TrebuchetPlatformModel
	> {

	public TrebuchetPlatformRenderer(EntityRendererProvider.Context ctx) {
		super(
			ctx,
			new TrebuchetPlatformModel(ctx.bakeLayer(ModEntityModels.TREBUCHET_PLATFORM)),
			BaseTurretRenderState::new
		);

		this.disableLookControlOnDeath();
	}
}
