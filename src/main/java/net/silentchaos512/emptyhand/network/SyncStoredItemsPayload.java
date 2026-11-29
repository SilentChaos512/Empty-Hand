package net.silentchaos512.emptyhand.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;
import net.silentchaos512.emptyhand.EmptyHand;
import net.silentchaos512.emptyhand.data.StoredItems;

import java.util.List;

/**
 * Sent from the server to the client to sync the player's stored items data
 **/
public record SyncStoredItemsPayload(List<ItemStack> items, int lockedSlot, int tutorialStage) implements CustomPacketPayload {

    public static final Type<SyncStoredItemsPayload> TYPE = new Type<>(EmptyHand.id("sync_stored_items"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncStoredItemsPayload> STREAM_CODEC = StreamCodec.composite(
            ItemStack.OPTIONAL_LIST_STREAM_CODEC, SyncStoredItemsPayload::items,
            ByteBufCodecs.VAR_INT, SyncStoredItemsPayload::lockedSlot,
            ByteBufCodecs.VAR_INT, SyncStoredItemsPayload::tutorialStage,
            SyncStoredItemsPayload::new
    );

    public SyncStoredItemsPayload(final StoredItems data) {
        this(data.toList(), data.getLockedSlot(), data.getTutorialStage());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
