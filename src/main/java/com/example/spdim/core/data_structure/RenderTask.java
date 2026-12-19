package com.example.spdim.core.data_structure;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;

import com.example.spdim.core.Macro;

public class RenderTask {
	public Object context;
	public Macro.RENDER_TYPE function;

	public RenderTask (Object context, Macro.RENDER_TYPE function) {
		this.context = context;
		this.function = function;
	}
}
