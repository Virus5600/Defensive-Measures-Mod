package com.virus5600.defensive_measures.renderer.entity.state;

import net.minecraft.world.entity.AnimationState;

import com.virus5600.defensive_measures.entity.turrets.tier3.TrebuchetPlatformEntity;

/**
 * A custom render state class for the {@link TrebuchetPlatformEntity Trebuchet Platform}, adding
 * the custom tracking for its miscellaneous animations.
 */
public class TrebuchetPlatformRenderState extends BlockTurretRenderState {
	public TrebuchetPlatformRenderState() {
		this.miscAnimStates.put("vibrate", new AnimationState());
	}
}
