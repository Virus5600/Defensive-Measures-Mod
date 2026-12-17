package com.virus5600.defensive_measures.renderer.entity.state;

import net.minecraft.client.renderer.block.BlockModelRenderState;

import com.virus5600.defensive_measures.entity.turrets.tier3.TrebuchetPlatformEntity;

/**
 * A specialized render state for turrets that uses block models for rendering, such as the
 * {@link TrebuchetPlatformEntity Trebuchet Platform}.
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class BlockTurretRenderState extends BaseTurretRenderState {
	public final BlockModelRenderState blockAmmo = new BlockModelRenderState();
}
