package net.silentchaos512.emptyhand.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.silentchaos512.emptyhand.EmptyHand;

/**
 * Sent from the server to the client to display a tutorial message
 **/
public record TutorialMessagePayload(int index) implements CustomPacketPayload {

    public static final Type<TutorialMessagePayload> TYPE = new Type<>(EmptyHand.id("tutorial_message"));

    public static final StreamCodec<ByteBuf, TutorialMessagePayload> STREAM_CODEC = ByteBufCodecs.VAR_INT
            .map(TutorialMessagePayload::new, TutorialMessagePayload::index);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
