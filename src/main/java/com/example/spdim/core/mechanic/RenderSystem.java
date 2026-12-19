package com.example.spdim.core.mechanic;

import com.example.spdim.core.data_structure.RenderTask;
import com.example.spdim.core.data_structure.MagicParticleData;
import com.example.spdim.core.renderer.MagicParticleRenderer;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class RenderSystem {
	private static final List<RenderTask> tasks = new ArrayList<>();

	public static void add(RenderTask task) {
		tasks.add(task);
	}

	public static void tick() {
		Iterator<RenderTask> iterator = tasks.iterator();

		while (iterator.hasNext()) {
			RenderTask task = iterator.next();

			MagicParticleData data = task.function.function.execute(
				task.context
			);

			if (data != null) {
				MagicParticleRenderer.render(
					data.pos_list(),
					data.velocity_list(),
					data.color_list()
				);
			}
		}
		clear();
	}

	public static void clear() {
		tasks.clear();
	}
}
