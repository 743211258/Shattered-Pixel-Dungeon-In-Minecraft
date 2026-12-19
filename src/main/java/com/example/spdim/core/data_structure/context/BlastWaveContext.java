package com.example.spdim.core.data_structure.context;

import net.minecraft.world.phys.Vec3;

public class BlastWaveContext {

	public final Vec3 origin;
	public final Vec3 velocity;

	public final float[][] colors;
	public final float[] weights;

	public BlastWaveContext(
			Vec3 origin,
			Vec3 velocity,
			float[][] colors,
			float[] weights
	) {
		this.origin = origin;
		this.velocity = velocity;
		this.colors = colors;
		this.weights = weights;
	}
}
