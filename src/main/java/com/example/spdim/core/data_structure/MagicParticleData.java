package com.example.spdim.core.data_structure;

import net.minecraft.world.phys.Vec3;
import java.util.List;

public record MagicParticleData(
	List<Vec3> pos_list,
	List<Vec3> velocity_list,
	List<float[]> color_list
) {}
