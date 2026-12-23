package net.silentchaos512.emptyhand;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.silentchaos512.emptyhand.data.StoredItems;
import net.silentchaos512.emptyhand.network.SyncStoredItemsPayload;
import net.silentchaos512.emptyhand.network.TutorialMessagePayload;

public final class EmptyHandData {

    private EmptyHandData() {
    }

    public static StoredItems get(Player player) {
        return player.getData(EmptyHand.STORED_ITEMS);
    }

    /**
     * Checks whether an inventory slot must be kept empty because the item taken from it is stored by Empty Hand.
     *
     * @param inventorySlot An index into the player's {@link Inventory} (hotbar slots are 0-8, off hand is 40)
     */
    public static boolean isSlotLocked(Player player, int inventorySlot) {
        final StoredItems data = get(player);
        if (inventorySlot == Inventory.SLOT_OFFHAND) {
            return EmptyHand.SYNCED_CONFIG.lockOffHandSlot() && !data.getItem(InteractionHand.OFF_HAND).isEmpty();
        }
        return EmptyHand.SYNCED_CONFIG.lockMainHandSlot()
                && inventorySlot == data.getLockedSlot()
                && !data.getItem(InteractionHand.MAIN_HAND).isEmpty();
    }

    /**
     * Gets the stored item for the given hand, or {@link ItemStack#EMPTY} if nothing is stored.
     */
    public static ItemStack getStoredStack(Player player, InteractionHand hand) {
        return get(player).getItem(hand);
    }

    public static void processEmptyHandRequest(Player player) {
        final StoredItems data = get(player);
        swapForHand(player, data, InteractionHand.MAIN_HAND);
        swapForHand(player, data, InteractionHand.OFF_HAND);

        setLockedSlot(player, data);

        if (player instanceof ServerPlayer serverPlayer) {
            incrementTutorialStage(data);
            syncDataWithClient(serverPlayer);
            sendTutorialMessage(serverPlayer);
        }
    }

    private static void setLockedSlot(Player player, StoredItems data) {
        if (player.getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) {
            data.setLockedSlot(player.getInventory().getSelectedSlot());
        } else {
            data.clearLockedSlot();
        }
    }

    /**
     * Swaps the item in the player's given hand with the item in Empty Hand's "storage slot".
     */
    private static void swapForHand(Player player, StoredItems data, InteractionHand hand) {
        ItemStack current = player.getItemInHand(hand);
        ItemStack previous = data.getItem(hand);
        player.setItemInHand(hand, previous);
        data.setItem(hand, current);
    }

    /**
     * Sends a tutorial message to the player, if appropriate.
     */
    public static void sendTutorialMessage(ServerPlayer player) {
        int completedStage = get(player).getTutorialStage();
        if (completedStage >= StoredItems.TUTORIAL_STAGES) {
            return;
        }
        PacketDistributor.sendToPlayer(player, new TutorialMessagePayload(completedStage + 1));
    }

    /**
     * Increment the tutorial stage, which determines which message will be shown, if any.
     */
    private static void incrementTutorialStage(StoredItems data) {
        int completedStage = data.getTutorialStage();
        if (completedStage < StoredItems.TUTORIAL_STAGES) {
            data.setTutorialStage(completedStage + 1);
        }
    }

    public static void syncDataWithClient(ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, new SyncStoredItemsPayload(get(player)));
    }
}
