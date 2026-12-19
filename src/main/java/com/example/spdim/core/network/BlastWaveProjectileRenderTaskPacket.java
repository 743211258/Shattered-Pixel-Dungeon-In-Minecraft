package com.example.spdim.core.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import com.example.spdim.core.data_structure.context.BlastWaveContext;
import com.example.spdim.core.Macro;
import com.example.spdim.core.mechanic.RenderSystem;
import com.example.spdim.core.data_structure.RenderTask;

import java.util.function.Supplier;

public class BlastWaveProjectileRenderTaskPacket {

	private final Vec3 origin;
	private final Vec3 forward;
	private final float[][] colors;
	private final float[] weights;

	public BlastWaveProjectileRenderTaskPacket(
			Vec3 origin,
			Vec3 forward,
			float[][] colors,
			float[] weights
	) {
		this.origin = origin;
		this.forward = forward;
		this.colors = colors;
		this.weights = weights;
	}

	public static void encode(BlastWaveProjectileRenderTaskPacket msg, FriendlyByteBuf buf) {
		buf.writeDouble(msg.origin.x);
		buf.writeDouble(msg.origin.y);
		buf.writeDouble(msg.origin.z);

		buf.writeDouble(msg.forward.x);
		buf.writeDouble(msg.forward.y);
		buf.writeDouble(msg.forward.z);

		buf.writeVarInt(msg.colors.length);

		for (int i = 0; i < msg.colors.length; i++) {
			buf.writeFloat(msg.colors[i][0]);
			buf.writeFloat(msg.colors[i][1]);
			buf.writeFloat(msg.colors[i][2]);
			buf.writeFloat(msg.weights[i]);
		}
	}

	public static BlastWaveProjectileRenderTaskPacket decode(FriendlyByteBuf buf) {
		Vec3 origin = new Vec3(
			buf.readDouble(),
			buf.readDouble(),
			buf.readDouble()
		);

		Vec3 forward = new Vec3(
			buf.readDouble(),
			buf.readDouble(),
			buf.readDouble()
		);

		int colorCount = buf.readVarInt();

		float[][] colors = new float[colorCount][3];
		float[] weights = new float[colorCount];

		for (int i = 0; i < colorCount; i++) {
			colors[i][0] = buf.readFloat();
			colors[i][1] = buf.readFloat();
			colors[i][2] = buf.readFloat();
			weights[i] = buf.readFloat();
		}

		return new BlastWaveProjectileRenderTaskPacket(origin, forward, colors, weights);
	}

	public static void handle(
			BlastWaveProjectileRenderTaskPacket msg,
			Supplier<NetworkEvent.Context> ctx
	) {
		ctx.get().enqueueWork(() -> {
			BlastWaveContext context = new BlastWaveContext(
				msg.origin,
				msg.forward,
				msg.colors,
				msg.weights
			);

			RenderTask task = new RenderTask(
				context,
				Macro.RENDER_TYPE.BLAST_WAVE
			);

			RenderSystem.add(task);
		});

		ctx.get().setPacketHandled(true);
	}
}
