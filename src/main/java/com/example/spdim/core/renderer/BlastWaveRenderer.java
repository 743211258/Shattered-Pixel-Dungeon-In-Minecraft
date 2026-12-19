package com.example.spdim.core.renderer;

import com.example.spdim.core.projectile.BlastWave;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class BlastWaveRenderer extends EntityRenderer<BlastWave> {

	public BlastWaveRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	public void render(
			BlastWave entity,
			float entityYaw,
			float partialTicks,
			PoseStack poseStack,
			MultiBufferSource buffer,
			int packedLight
	) {
		// Intentionally empty: BlastWave is invisible.
	}

	@Override
	public ResourceLocation getTextureLocation(BlastWave entity) {
		return null;
	}
}
