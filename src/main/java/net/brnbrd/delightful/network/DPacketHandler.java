package net.brnbrd.delightful.network;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.brnbrd.delightful.Util;
import net.brnbrd.delightful.common.item.knife.compat.botania.TerraKnifeItem;
import net.brnbrd.delightful.compat.Modid;
import net.brnbrd.delightful.compat.botania.BotaniaCompat;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;

public class DPacketHandler {
	public record LeftClick() implements CustomPacketPayload {
		public static final LeftClick INSTANCE = new LeftClick();
		public static final Type<LeftClick> TYPE = new Type<>(Util.delight("terra_knife_left_click"));
		public static final StreamCodec<RegistryFriendlyByteBuf, LeftClick> CODEC = StreamCodec.unit(INSTANCE);

		@Override
		public Type<LeftClick> type() {
			return TYPE;
		}
	}

	public static void register(RegisterPayloadHandlersEvent event) {
		if (Modid.BTA.loaded() && BotaniaCompat.available()) {
			event.registrar("1").executesOn(HandlerThread.NETWORK).playToServer(LeftClick.TYPE, LeftClick.CODEC, (payload, context) -> {
				ServerPlayer player = (ServerPlayer) context.player();
				// the swing resets this
				float strength = player.getAttackStrengthScale(0F);
				context.enqueueWork(() -> {
					var stack = player.getMainHandItem();
					if (stack.getItem() instanceof TerraKnifeItem knife) knife.handle(player, stack, strength);
				});
			});
		}
	}

	public static void sendLeftClick() {
		ClientPacketDistributor.sendToServer(LeftClick.INSTANCE);
	}
}
