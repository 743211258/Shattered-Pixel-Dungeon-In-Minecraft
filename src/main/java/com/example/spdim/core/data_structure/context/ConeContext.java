package com.example.spdim.core.data_structure.context;

import net.minecraft.world.phys.Vec3;

public class ConeContext {
	public Vec3 origin;
	public Vec3 forward;

	public float[][] colors;
	public float[] weights;

	public ConeContext(
		Vec3 origin,
		Vec3 forward,
		float[][] colors,
		float[] weights
	) {
		this.origin = origin;
		this.forward = forward.normalize();
		this.colors = colors;
		this.weights = weights;
	}
}
