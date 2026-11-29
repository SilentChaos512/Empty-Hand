package net.silentchaos512.emptyhand.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.silentchaos512.emptyhand.EmptyHand;
import net.silentchaos512.emptyhand.EmptyHandData;

/**
 * Sent from the client to the server to empty hands
 **/
public record EmptyHandRequestPayload() implements CustomPacketPayload {

    public static final EmptyHandRequestPayload INSTANCE = new EmptyHandRequestPayload();

    public static final Type<EmptyHandRequestPayload> TYPE = new Type<>(EmptyHand.id("empty_hand_request"));

    public static final StreamCodec<ByteBuf, EmptyHandRequestPayload> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(final EmptyHandRequestPayload payload, final IPayloadContext context) {
        // handlers run on the main thread by default
        EmptyHandData.processEmptyHandRequest(context.player());
    }
}
