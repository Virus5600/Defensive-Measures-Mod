package com.virus5600.defensive_measures.model.entity.tier3;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.AnimationState;

import com.virus5600.defensive_measures.animations.Animation;
import com.virus5600.defensive_measures.animations.entity.CommonTurretAnimation;
import com.virus5600.defensive_measures.animations.entity.tier3.TrebuchetPlatformAnimation;
import com.virus5600.defensive_measures.model.entity.BaseTurretModel;
import com.virus5600.defensive_measures.renderer.entity.state.TrebuchetPlatformRenderState;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 *
 * @version 1.0
 */
public class TrebuchetPlatformModel extends BaseTurretModel<TrebuchetPlatformRenderState> {
	private final List<ModelPart> BLOCK_PROJECTILE_CHAIN;
	private final ModelPart BLOCK_PROJECTILE_BONE;
	public final ModelPart MINIMAP_ICON;

	protected final static String[] TEXTURES = new String[]{
		"trebuchet_platform.png"
	};

	public TrebuchetPlatformModel(ModelPart root) {
		super(
			root, "trebuchet_platform", TEXTURES,

			root.getChild("base").getChild("platform")
				.getChild("rotating_platform"),
			root.getChild("base").getChild("platform")
				.getChild("rotating_platform"),

			TrebuchetPlatformAnimation.ANIM_TREBUCHET_PLATFORM_SHOOT,
			TrebuchetPlatformAnimation.ANIM_TREBUCHET_PLATFORM_DEATH,
			new AnimationDefinition[] {TrebuchetPlatformAnimation.ANIM_TREBUCHET_PLATFORM_SETUP},
			new AnimationDefinition[] {TrebuchetPlatformAnimation.ANIM_TREBUCHET_PLATFORM_TEARDOWN},
			TrebuchetPlatformAnimation.ANIM_TREBUCHET_PLATFORM_IDLE,
			4f
		);

		this.miscAnims.put(
			"vibrate",
			new Animation(
				root,
				CommonTurretAnimation
					.createVibrateAnimation(
						root.getChild("base"),
						1.0F, 1.0F
					)
			)
		);

		this.MINIMAP_ICON = root.getChild("base").getChild("platform")
			.getChild("rotating_platform");

		String[] boneChainNames = {
			"base",
			"platform",
			"rotating_platform",
			"vertical_frame_support",
			"axel_base",
			"axel",
			"arm",
			"inner_arm",
			"outer_arm",
			"sling",
			"inner_sling_rope",
			"inner_sling_rope2",
			"inner_projectile_holder",
			"middle_projectile_holder",
			"block_projectile"
		};

		List<ModelPart> chain = new ArrayList<>(boneChainNames.length + 1);
		ModelPart current = root;
		chain.add(root);

		for (String boneName : boneChainNames) {
			current = current.getChild(boneName);
			chain.add(current);
		}

		this.BLOCK_PROJECTILE_CHAIN = List.copyOf(chain);
		this.BLOCK_PROJECTILE_BONE = current;
		this.BLOCK_PROJECTILE_BONE.skipDraw = true;
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(103, 112).addBox(-16.0F, -1.0F, -16.0F, 32.0F, 1.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition platform = base.addOrReplaceChild("platform", CubeListBuilder.create().texOffs(119, 87).addBox(-12.0F, -2.0F, -12.0F, 24.0F, 1.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition rotating_platform = platform.addOrReplaceChild("rotating_platform", CubeListBuilder.create().texOffs(135, 70).addBox(-8.0F, -2.0F, -8.0F, 16.0F, 1.0F, 16.0F, new CubeDeformation(-0.01F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		PartDefinition base_frame = rotating_platform.addOrReplaceChild("base_frame", CubeListBuilder.create().texOffs(118, 0).addBox(-6.0F, -2.0F, -8.0F, 12.0F, 1.0F, 37.0F, new CubeDeformation(0.0F))
			.texOffs(0, 26).addBox(-6.0F, -2.0F, 29.0F, 12.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.25F, 0.0F));


		base_frame.addOrReplaceChild("z_frame", CubeListBuilder.create().texOffs(0, 0).addBox(6.0F, -2.0F, -26.0F, 2.0F, 2.0F, 57.0F, new CubeDeformation(0.0F))
			.texOffs(0, 59).addBox(-8.0F, -2.0F, -26.0F, 2.0F, 2.0F, 57.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		base_frame.addOrReplaceChild("x_frame", CubeListBuilder.create().texOffs(0, 112).addBox(8.0F, -2.0F, -13.0F, 16.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(0, 112).addBox(-24.0F, -2.0F, -13.0F, 16.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		base_frame.addOrReplaceChild("sling_channel", CubeListBuilder.create().texOffs(129, 38).addBox(-4.0F, -1.0F, -1.0F, 8.0F, 1.0F, 30.0F, new CubeDeformation(0.0F))
			.texOffs(27, 151).addBox(2.0F, -3.0F, -1.0F, 2.0F, 2.0F, 30.0F, new CubeDeformation(0.0F))
			.texOffs(27, 151).addBox(-4.0F, -3.0F, -1.0F, 2.0F, 2.0F, 30.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition lever_base = base_frame.addOrReplaceChild("lever_base", CubeListBuilder.create().texOffs(0, 0).addBox(5.0F, -10.0F, -13.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
			.texOffs(0, 0).addBox(-6.0F, -10.0F, -13.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 30.0F));

		PartDefinition levers = lever_base.addOrReplaceChild("levers", CubeListBuilder.create().texOffs(85, 77).addBox(-7.0F, -0.5F, -0.5F, 14.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.5F, -11.0F));

		levers.addOrReplaceChild("left_pulley", CubeListBuilder.create().texOffs(30, 2).addBox(0.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(11, 0).addBox(-0.5F, -1.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.75F))
			.texOffs(15, 0).addBox(-0.5F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.75F)), PartPose.offset(7.0F, 0.0F, 0.0F));
		levers.addOrReplaceChild("right_pulley", CubeListBuilder.create().texOffs(30, 2).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(11, 0).addBox(-1.5F, -1.0F, -3.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.75F))
			.texOffs(15, 0).addBox(-1.5F, -3.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.75F)), PartPose.offset(-7.0F, 0.0F, 0.0F));

		PartDefinition rope_spool = levers.addOrReplaceChild("rope_spool", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		rope_spool.addOrReplaceChild("rope_r1", CubeListBuilder.create().texOffs(89, 110).addBox(-4.5F, -1.0F, -1.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition frame_support = base_frame.addOrReplaceChild("frame_support", CubeListBuilder.create(), PartPose.offset(0.0F, 2.0F, 0.0F));

		frame_support.addOrReplaceChild("upper_right_frame_support_r1", CubeListBuilder.create().texOffs(26, 118).addBox(-1.0F, -2.0F, -15.0F, 2.0F, 2.0F, 31.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-15.0F, -2.0F, 1.0F, 0.0F, 0.5236F, 0.0F));
		frame_support.addOrReplaceChild("upper_left_frame_support_r1", CubeListBuilder.create().texOffs(39, 213).addBox(-1.0F, -2.0F, -8.0F, 2.0F, 2.0F, 18.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(14.0F, -2.0F, -17.0F, 0.0F, 1.0472F, 0.0F));
		frame_support.addOrReplaceChild("lower_right_frame_support_r1", CubeListBuilder.create().texOffs(39, 213).addBox(-1.0F, -2.0F, -8.0F, 2.0F, 2.0F, 18.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-14.0F, -2.0F, -17.0F, 0.0F, -1.0472F, 0.0F));
		frame_support.addOrReplaceChild("lower_left_frame_support_r1", CubeListBuilder.create().texOffs(26, 118).addBox(-1.0F, -2.0F, -15.0F, 2.0F, 2.0F, 31.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(15.0F, -2.0F, 1.0F, 0.0F, -0.5236F, 0.0F));

		PartDefinition vertical_frame_support = rotating_platform.addOrReplaceChild("vertical_frame_support", CubeListBuilder.create(), PartPose.offset(0.0F, -0.25F, 0.0F));

		PartDefinition left_side_diagonal_frame_support = vertical_frame_support.addOrReplaceChild("left_side_diagonal_frame_support", CubeListBuilder.create(), PartPose.offset(20.0F, -2.5F, -12.0F));

		left_side_diagonal_frame_support.addOrReplaceChild("left_side_diagonal_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, -48.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2705F));

		PartDefinition right_side_diagonal_frame_support = vertical_frame_support.addOrReplaceChild("right_side_diagonal_frame_support", CubeListBuilder.create(), PartPose.offset(-20.0F, -2.5F, -12.0F));

		right_side_diagonal_frame_support.addOrReplaceChild("right_side_diagonal_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, -48.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2705F));

		PartDefinition left_vertical_frame_support = vertical_frame_support.addOrReplaceChild("left_vertical_frame_support", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, -48.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -3.0F, -12.0F));

		left_vertical_frame_support.addOrReplaceChild("left_back_diagonal_support_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 25.0F, 2.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(0.0F, -14.0F, 8.6602F, 0.9163F, 0.0F, 0.0F));
		left_vertical_frame_support.addOrReplaceChild("left_back_diagonal_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -46.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
		left_vertical_frame_support.addOrReplaceChild("left_front_diagonal_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -46.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition right_vertical_frame_support = vertical_frame_support.addOrReplaceChild("right_vertical_frame_support", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, -48.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.0F, -3.0F, -12.0F));

		right_vertical_frame_support.addOrReplaceChild("right_back_diagonal_support_frame_support_r1", CubeListBuilder.create().texOffs(55, 206).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 25.0F, 2.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(0.0F, -14.0F, 8.6602F, 0.9163F, 0.0F, 0.0F));
		right_vertical_frame_support.addOrReplaceChild("right_back_diagonal_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -46.0F, 0.0F, 0.2618F, 0.0F, 0.0F));
		right_vertical_frame_support.addOrReplaceChild("right_front_diagonal_frame_support_r1", CubeListBuilder.create().texOffs(55, 183).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 48.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -46.0F, 0.0F, -0.2618F, 0.0F, 0.0F));

		PartDefinition axel_base = vertical_frame_support.addOrReplaceChild("axel_base", CubeListBuilder.create().texOffs(79, 33).addBox(6.0F, -10.0F, -3.0F, 2.0F, 10.0F, 6.0F, new CubeDeformation(0.0F))
			.texOffs(62, 33).addBox(-8.0F, -10.0F, -3.0F, 2.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -51.0F, -12.0F));

		PartDefinition axel = axel_base.addOrReplaceChild("axel", CubeListBuilder.create().texOffs(81, 97).addBox(-9.0F, -0.5F, -0.5F, 18.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.5F, 0.0F));

		PartDefinition arm = axel.addOrReplaceChild("arm", CubeListBuilder.create().texOffs(131, 146).addBox(-2.0F, -2.0F, -24.0F, 4.0F, 4.0F, 32.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition counter_weight = arm.addOrReplaceChild("counter_weight", CubeListBuilder.create().texOffs(0, 31).addBox(-6.0F, -1.0F, -1.0F, 12.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(43, 78).addBox(-5.0F, -2.0F, -2.0F, 2.0F, 32.0F, 4.0F, new CubeDeformation(0.0F))
			.texOffs(43, 78).addBox(3.0F, -2.0F, -2.0F, 2.0F, 32.0F, 4.0F, new CubeDeformation(0.0F))
			.texOffs(63, 109).addBox(-3.0F, 29.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -21.0F, 0.7854F, 0.0F, 0.0F));

		counter_weight.addOrReplaceChild("counter_weight_bucket_holder", CubeListBuilder.create().texOffs(74, 60).addBox(-4.0F, -2.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F))
			.texOffs(74, 80).addBox(-4.0F, 1.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 25.0F, 0.0F));
		counter_weight.addOrReplaceChild("counter_weight_bucket", CubeListBuilder.create().texOffs(22, 1).addBox(2.0F, 21.0F, -8.0F, 1.0F, 7.0F, 16.0F, new CubeDeformation(0.0F))
			.texOffs(13, 25).addBox(-3.0F, 21.0F, -8.0F, 1.0F, 7.0F, 16.0F, new CubeDeformation(0.0F))
			.texOffs(46, 1).addBox(-2.0F, 22.0F, -8.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(41, 9).addBox(-2.0F, 22.0F, 7.0F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(0, 60).addBox(-3.0F, 28.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F))
			.texOffs(9, 9).addBox(-2.0F, 21.0F, -8.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
			.texOffs(0, 17).addBox(-2.0F, 21.0F, 2.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
			.texOffs(82, 36).addBox(-2.0F, 22.0F, -7.0F, 4.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition inner_arm = arm.addOrReplaceChild("inner_arm", CubeListBuilder.create().texOffs(133, 182).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 32.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 8.0F));

		PartDefinition outer_arm = inner_arm.addOrReplaceChild("outer_arm", CubeListBuilder.create().texOffs(141, 216).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 24.0F, new CubeDeformation(0.0F))
			.texOffs(29, 2).addBox(-0.5F, 1.0F, 15.25F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
			.texOffs(29, 2).addBox(-0.5F, 1.0F, 20.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 31.0F));

		PartDefinition sling = outer_arm.addOrReplaceChild("sling", CubeListBuilder.create().texOffs(65, 60).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F))
			.texOffs(67, 83).addBox(-0.5F, 2.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 2.5F, 21.5F, 0.0873F, 0.0F, 0.0F));

		outer_arm.addOrReplaceChild("hook", CubeListBuilder.create().texOffs(30, 5).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(31, 3).addBox(-0.5F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 23.0F));

		PartDefinition inner_sling_rope = sling.addOrReplaceChild("inner_sling_rope", CubeListBuilder.create().texOffs(62, 83).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 7.75F, 0.0F, -1.0036F, 0.0F, 0.0F));

		PartDefinition inner_sling_rope2 = inner_sling_rope.addOrReplaceChild("inner_sling_rope2", CubeListBuilder.create().texOffs(67, 85).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition inner_projectile_holder = inner_sling_rope2.addOrReplaceChild("inner_projectile_holder", CubeListBuilder.create().texOffs(90, 105).addBox(-2.0F, -0.25F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 1.309F, 0.0F, 0.0F));

		PartDefinition middle_projectile_holder = inner_projectile_holder.addOrReplaceChild("middle_projectile_holder", CubeListBuilder.create().texOffs(100, 105).addBox(-2.0F, -0.25F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 1.6581F, 0.0F, 0.0F));

		middle_projectile_holder.addOrReplaceChild("block_projectile", CubeListBuilder.create().texOffs(62, 0).addBox(-8.0F, -8.1F, -7.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(-7.0F)), PartPose.offset(0.0F, 1.25F, 0.25F));

		PartDefinition outer_projectile_holder = middle_projectile_holder.addOrReplaceChild("outer_projectile_holder", CubeListBuilder.create().texOffs(95, 101).addBox(-2.0F, -0.25F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition outer_sling_rope = outer_projectile_holder.addOrReplaceChild("outer_sling_rope", CubeListBuilder.create().texOffs(67, 84).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition outer_sling_rope2 = outer_sling_rope.addOrReplaceChild("outer_sling_rope2", CubeListBuilder.create().texOffs(62, 85).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition outer_sling_connector = outer_sling_rope2.addOrReplaceChild("outer_sling_connecter", CubeListBuilder.create().texOffs(62, 84).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.25F))
			.texOffs(62, 60).addBox(-1.0F, 5.25F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.0F, 5.5F, 0.0F, 0.2618F, 0.0F, 0.0F));

		outer_sling_connector.addOrReplaceChild("outer_sling_connector_pole", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition lever_rope = outer_arm.addOrReplaceChild("lever_rope", CubeListBuilder.create(), PartPose.offset(0.0F, 3.0F, 16.75F));

		PartDefinition left_rope = lever_rope.addOrReplaceChild("left_rope", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.4363F));

		PartDefinition left_upper_rope = left_rope.addOrReplaceChild("left_upper_rope", CubeListBuilder.create().texOffs(62, 60).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition left_lower_rope = left_upper_rope.addOrReplaceChild("left_lower_rope", CubeListBuilder.create().texOffs(62, 60).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 6.5F, 0.0F));

		PartDefinition left_lower_rope2 = left_lower_rope.addOrReplaceChild("left_lower_rope2", CubeListBuilder.create().texOffs(62, 61).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 3.5F, 0.0F));

		PartDefinition left_lower_rope3 = left_lower_rope2.addOrReplaceChild("left_lower_rope3", CubeListBuilder.create().texOffs(62, 62).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope4 = left_lower_rope3.addOrReplaceChild("left_lower_rope4", CubeListBuilder.create().texOffs(62, 63).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope5 = left_lower_rope4.addOrReplaceChild("left_lower_rope5", CubeListBuilder.create().texOffs(62, 65).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope6 = left_lower_rope5.addOrReplaceChild("left_lower_rope6", CubeListBuilder.create().texOffs(62, 66).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope7 = left_lower_rope6.addOrReplaceChild("left_lower_rope7", CubeListBuilder.create().texOffs(62, 67).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope8 = left_lower_rope7.addOrReplaceChild("left_lower_rope8", CubeListBuilder.create().texOffs(62, 68).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope9 = left_lower_rope8.addOrReplaceChild("left_lower_rope9", CubeListBuilder.create().texOffs(62, 69).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope10 = left_lower_rope9.addOrReplaceChild("left_lower_rope10", CubeListBuilder.create().texOffs(62, 70).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope11 = left_lower_rope10.addOrReplaceChild("left_lower_rope11", CubeListBuilder.create().texOffs(62, 74).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition left_lower_rope12 = left_lower_rope11.addOrReplaceChild("left_lower_rope12", CubeListBuilder.create().texOffs(62, 81).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		left_lower_rope12.addOrReplaceChild("left_rope_end", CubeListBuilder.create(), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_rope = lever_rope.addOrReplaceChild("right_rope", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition right_upper_rope = right_rope.addOrReplaceChild("right_upper_rope", CubeListBuilder.create().texOffs(67, 60).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right_lower_rope = right_upper_rope.addOrReplaceChild("right_lower_rope", CubeListBuilder.create().texOffs(67, 60).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 6.5F, 0.0F));

		PartDefinition right_lower_rope2 = right_lower_rope.addOrReplaceChild("right_lower_rope2", CubeListBuilder.create().texOffs(67, 61).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 3.5F, 0.0F));

		PartDefinition right_lower_rope3 = right_lower_rope2.addOrReplaceChild("right_lower_rope3", CubeListBuilder.create().texOffs(67, 62).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope4 = right_lower_rope3.addOrReplaceChild("right_lower_rope4", CubeListBuilder.create().texOffs(67, 63).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope5 = right_lower_rope4.addOrReplaceChild("right_lower_rope5", CubeListBuilder.create().texOffs(67, 65).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope6 = right_lower_rope5.addOrReplaceChild("right_lower_rope6", CubeListBuilder.create().texOffs(67, 66).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope7 = right_lower_rope6.addOrReplaceChild("right_lower_rope7", CubeListBuilder.create().texOffs(67, 68).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope8 = right_lower_rope7.addOrReplaceChild("right_lower_rope8", CubeListBuilder.create().texOffs(67, 69).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope9 = right_lower_rope8.addOrReplaceChild("right_lower_rope9", CubeListBuilder.create().texOffs(67, 70).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope10 = right_lower_rope9.addOrReplaceChild("right_lower_rope10", CubeListBuilder.create().texOffs(67, 74).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope11 = right_lower_rope10.addOrReplaceChild("right_lower_rope11", CubeListBuilder.create().texOffs(67, 77).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		PartDefinition right_lower_rope12 = right_lower_rope11.addOrReplaceChild("right_lower_rope12", CubeListBuilder.create().texOffs(67, 81).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offset(0.0F, 9.5F, 0.0F));

		right_lower_rope12.addOrReplaceChild("right_rope_end", CubeListBuilder.create(), PartPose.offset(0.0F, 9.5F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	// /////// //
	// METHODS //
	// /////// //

	@Override
	public void setupAnim(@NonNull TrebuchetPlatformRenderState state) {
		super.setupAnim(state);

		if (state.isSettingUp || state.isTearingDown) {
			return;
		}

		// Run the idle animation indefinitely...
		if (
			state.setupAnimationState.isStarted()
				|| state.teardownAnimationState.isStarted()
				|| state.shootAnimationState.isStarted()
				|| state.deathAnimationState.isStarted()
		) {
			state.idleAnimationState.stop();
		}
		else {
			// Keep the idle animation indefinitely to retain its shape.
			this.idleAnim.apply(1, 1F);
		}
	}

	public boolean isBlockProjectileVisible() {
		return this.BLOCK_PROJECTILE_BONE.visible
			&& Math.abs(this.BLOCK_PROJECTILE_BONE.xScale) > 1e-4F
			&& Math.abs(this.BLOCK_PROJECTILE_BONE.yScale) > 1e-4F
			&& Math.abs(this.BLOCK_PROJECTILE_BONE.zScale) > 1e-4F
			;
	}

	public void translateToBlockProjectile(PoseStack poseStack) {
		for (ModelPart part : this.BLOCK_PROJECTILE_CHAIN) {
			part.translateAndRotate(poseStack);
		}
	}

	// //////////////// //
	// ABSTRACT METHODS //
	// //////////////// //

	@Override
	protected float getMinPitch() {
		return 0;
	}

	@Override
	protected float getMaxPitch() {
		return 0;
	}
}
