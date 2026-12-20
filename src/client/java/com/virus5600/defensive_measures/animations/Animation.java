package com.virus5600.defensive_measures.animations;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.AnimationState;

/**
 * Represents an animation with its associated keyframe animation, definition, and behavior
 * regarding holding the last frame.
 *
 * @param anim          The keyframe animation associated with this animation, represented by a {@link KeyframeAnimation} object.
 * @param definition    The definition of the animation, represented by an {@link AnimationDefinition} object, which includes properties such as length and looping behavior.
 * @param holdLastFrame Indicates whether the animation should hold its last frame when finished. If true, the animation will remain on its last frame instead of resetting to the initial state.
 *
 * @since 1.2.0-beta
 * @author <a href="https://github.com/Virus5600">Virus5600</a>
 */
public record Animation(
	KeyframeAnimation anim,
	AnimationDefinition definition,
	boolean holdLastFrame
) {
	/**
	 * Creates a new instance of the {@code Animation} record with the specified keyframe animation
	 * and definition, and sets the {@code holdLastFrame} property to false by default.
	 *
	 * @param anim       The keyframe animation associated with this animation, represented by a {@link KeyframeAnimation} object.
	 * @param definition The definition of the animation, represented by an {@link AnimationDefinition} object, which includes properties such as length and looping behavior.
	 */
	public Animation(KeyframeAnimation anim, AnimationDefinition definition) {
		this(anim, definition, false);
	}

	/**
	 * Creates a new instance of the {@code Animation} record with the specified animation
	 * definition and hold last frame behavior. A {@link ModelPart} is provided to bake the
	 * animation definition into a {@link KeyframeAnimation}.
	 *
	 * @param root          The root {@link ModelPart} used to bake the animation definition into a {@link KeyframeAnimation}.
	 * @param definition    The definition of the animation, represented by an {@link AnimationDefinition} object, which includes properties such as length and looping behavior.
	 * @param holdLastFrame Indicates whether the animation should hold its last frame when finished. If true, the animation will remain on its last frame instead of resetting to the initial state.
	 */
	public Animation(ModelPart root, AnimationDefinition definition, boolean holdLastFrame) {
		this(definition.bake(root), definition, holdLastFrame);
	}

	/**
	 * Creates a new instance of the {@code Animation} record with the specified animation
	 * definition. A {@link ModelPart} is provided to bake the animation definition into a
	 * {@link KeyframeAnimation}. The {@code holdLastFrame} property is set to {@code false} by
	 * default.
	 *
	 * @param root       The root {@link ModelPart} used to bake the animation definition into a {@link KeyframeAnimation}.
	 * @param definition  The definition of the animation, represented by an {@link AnimationDefinition} object, which includes properties such as length and looping behavior.
	 */
	public Animation(ModelPart root, AnimationDefinition definition) {
		this(definition.bake(root), definition, false);
	}

	/**
	 * Determines whether the animation is set to loop based on its definition.
	 *
	 * @return {@code true} if the animation is set to loop; {@code false} otherwise.
	 */
	public boolean looping() {
		return this.definition.looping();
	}

	/**
	 * Stops the animation if it has finished playing based on the provided entity age in ticks.
	 *
	 * @param state      The {@link AnimationState} representing the current state of the animation.
	 * @param ageInTicks The current age of the entity in ticks (including partial ticks).
	 */
	public void stopIfFinished(AnimationState state, float ageInTicks) {
		if (state.isStarted() && !this.looping() && !this.holdLastFrame) {
			long durationMs = (long) (this.definition.lengthInSeconds() * 1000);
			if (state.getTimeInMillis(ageInTicks) >= durationMs) {
				state.stop();
			}
		}
	}
}
