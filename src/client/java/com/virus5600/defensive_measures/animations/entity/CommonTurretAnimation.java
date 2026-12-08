package com.virus5600.defensive_measures.animations.entity;

import net.minecraft.client.animation.*;
import net.minecraft.client.model.geom.ModelPart;

import com.virus5600.defensive_measures._helper.accessor.model.ModelPartExtensions;

import java.util.List;

/**
 * A class containing static methods for creating common turret animations.
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public class CommonTurretAnimation {
	/**
	 * Creates a pop-up animation for the setup.
	 * <br><br>
	 * The "pop-up" animation is just the turret sliding up from below the ground for 2.5 seconds.
	 *
	 * @param root   the root model part
	 * @param height the height to slide up (in blocks)
	 *
	 * @return the animation definition
	 *
	 * @see #createPopDownTeardownAnimation(ModelPart, float)
	 */
	public static AnimationDefinition createPopUpSetupAnimation(ModelPart root, float height) {
		ModelPartExtensions rootExt = ((ModelPartExtensions) (Object) root);
		String firstBone = "root";
		float startHeight = -Math.abs(height) * 16.0F;

		if (rootExt != null) {
			List<String> rootChildrenNames = rootExt.dm$getChildrenNames();

			if (rootChildrenNames.contains("base")) {
				firstBone = "base";
			}
		}

		return AnimationDefinition.Builder.withLength(2.5f)
			.addAnimation(firstBone, new AnimationChannel(AnimationChannel.Targets.POSITION,
				new Keyframe(0f, KeyframeAnimations.posVec(0f, startHeight, 0f), AnimationChannel.Interpolations.CATMULLROM),
				new Keyframe(2.5f, KeyframeAnimations.posVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)
			))
			.build();
	}

	/**
	 * Creates a pop-down animation for the teardown.
	 * <br><br>
	 * The "pop-down" animation is just the turret sliding down into the ground for 2.5 seconds.
	 *
	 * @param root   the root model part
	 * @param height the height to slide down (in blocks)
	 *
	 * @return the animation definition
	 *
	 * @see #createPopDownTeardownAnimation(ModelPart, float)
	 */
	public static AnimationDefinition createPopDownTeardownAnimation(ModelPart root, float height) {
		ModelPartExtensions rootExt = ((ModelPartExtensions) (Object) root);
		String firstBone = "root";
		float endHeight = -Math.abs(height) * 16.0F;

		if (rootExt != null) {
			List<String> rootChildrenNames = rootExt.dm$getChildrenNames();

			if (rootChildrenNames.contains("base")) {
				firstBone = "base";
			}
		}

		return AnimationDefinition.Builder.withLength(2.5f)
			.addAnimation(firstBone, new AnimationChannel(AnimationChannel.Targets.POSITION,
				new Keyframe(0.0f, KeyframeAnimations.posVec(0f, 1f, 0f), AnimationChannel.Interpolations.CATMULLROM),
				new Keyframe(2.5f, KeyframeAnimations.posVec(0f, endHeight, 0f), AnimationChannel.Interpolations.CATMULLROM)
			))
			.build();
	}

	/**
	 * Creates a scale-up animation for the setup.
	 * <br><br>
	 * The "scale-up" animation is just the turret scaling up from scale 0 to scale 1 for 2.5
	 * seconds.
	 *
	 * @param root the root model part
	 *
	 * @return the animation definition
	 */
	public static AnimationDefinition createScaleUpSetupAnimation(ModelPart root) {
		ModelPartExtensions rootExt = ((ModelPartExtensions) (Object) root);
		String firstBone = "root";

		if (rootExt != null) {
			List<String> rootChildrenNames = rootExt.dm$getChildrenNames();

			if (rootChildrenNames.contains("base")) {
				firstBone = "base";
			}
		}

		return AnimationDefinition.Builder.withLength(2.5f)
			.addAnimation(firstBone, new AnimationChannel(AnimationChannel.Targets.SCALE,
				new Keyframe(0f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM),
				new Keyframe(2.5f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM)
			))
			.build();
	}

	/**
	 * Creates a scale-down animation for the teardown.
	 * <br><br>
	 * The "scale-down" animation is just the turret scaling down from scale 1 to scale 0 for 2.5
	 * seconds.
	 *
	 * @param root the root model part
	 *
	 * @return the animation definition
	 */
	public static AnimationDefinition createScaleDownAnimation(ModelPart root) {
		ModelPartExtensions rootExt = ((ModelPartExtensions) (Object) root);
		String firstBone = "root";

		if (rootExt != null) {
			List<String> rootChildrenNames = rootExt.dm$getChildrenNames();

			if (rootChildrenNames.contains("base")) {
				firstBone = "base";
			}
		}

		return AnimationDefinition.Builder.withLength(2.5f)
			.addAnimation(firstBone, new AnimationChannel(AnimationChannel.Targets.SCALE,
				new Keyframe(0f, KeyframeAnimations.scaleVec(1f, 1f, 1f), AnimationChannel.Interpolations.CATMULLROM),
				new Keyframe(2.5f, KeyframeAnimations.scaleVec(0f, 0f, 0f), AnimationChannel.Interpolations.CATMULLROM)
			))
			.build();
	}

	/**
	 * Creates a short, damped translational vibration animation for when a turret or siege weapon
	 * is jammed or obstructed (e.g., insufficient clearance).
	 * <br><br>
	 * Defaults to a {@code 0.5F}-second mechanical shudder with a peak horizontal offset of
	 * {@code 0.75F} model pixels.
	 *
	 * @param root the root model part
	 *
	 * @return the animation definition
	 *
	 * @see #createVibrateAnimation(ModelPart, float, float)
	 */
	public static AnimationDefinition createVibrateAnimation(ModelPart root) {
		return createVibrateAnimation(root, 0.5F, 0.75F);
	}

	/**
	 * Creates a damped translational vibration animation for when a turret or siege weapon is jammed
	 * or obstructed, procedurally generating keyframes at a fixed oscillation rate so longer
	 * durations maintain a crisp, consistent shudder speed.
	 *
	 * @param root        the root model part
	 * @param duration    the total duration of the vibration (in seconds)
	 * @param maxOffsetPx the initial peak horizontal displacement of the shudder (in model pixels, 16px = 1 block)
	 *
	 * @return the animation definition
	 */
	public static AnimationDefinition createVibrateAnimation(ModelPart root, float duration, float maxOffsetPx) {
		ModelPartExtensions rootExt = ((ModelPartExtensions) (Object) root);
		String firstBone = "root";

		if (rootExt != null) {
			List<String> rootChildrenNames = rootExt.dm$getChildrenNames();

			if (rootChildrenNames.contains("base")) {
				firstBone = "base";
			}
		}

		// 1 tick (20 Hz) per jolt keeps frequency constant regardless of duration
		float stepSeconds = 0.05F;
		float safeDuration = Math.max(0.1F, duration);
		float offset = Math.abs(maxOffsetPx);
		int steps = Math.max(2, Math.round(safeDuration / stepSeconds));

		Keyframe[] keyframes = new Keyframe[steps + 1];
		keyframes[0] = new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR);

		for (int i = 1; i < steps; i++) {
			float time = i * stepSeconds;
			// Normalized progress through the animation (0.0 to 1.0)
			float progress = time / safeDuration;
			// Quadratic decay to zero for the offset (damping)
			float damping = (1.0F - progress) * (1.0F - progress);
			// Alternate left/right for each step
			float direction = (i % 2 == 1) ? 1.0F : -1.0F;

			float x = direction * offset * damping;
			// Alternate up/down for each step
			float y = (i % 2 == 1) ? (offset * 0.25F * damping) : 0.0F;
			float z = -direction * (offset * 0.65F) * damping;

			keyframes[i] = new Keyframe(time, KeyframeAnimations.posVec(x, y, z), AnimationChannel.Interpolations.LINEAR);
		}

		// Guarantee exact return to origin at the end of the clip
		keyframes[steps] = new Keyframe(safeDuration, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR);

		return AnimationDefinition.Builder.withLength(safeDuration)
			.addAnimation(firstBone, new AnimationChannel(AnimationChannel.Targets.POSITION, keyframes))
			.build();
	}
}
