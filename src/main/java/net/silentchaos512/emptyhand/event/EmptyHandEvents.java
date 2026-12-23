package net.silentchaos512.emptyhand.event;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingSwapItemsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.silentchaos512.emptyhand.EmptyHand;
import net.silentchaos512.emptyhand.EmptyHandData;
import net.silentchaos512.emptyhand.data.StoredItems;

public final class EmptyHandEvents {

    private EmptyHandEvents() {
    }

    @EventBusSubscriber(modid = EmptyHand.MOD_ID)
    public static final class ModHandler {

        @SubscribeEvent
        public static void onLoadConfig(final ModConfigEvent.Loading event) {
            bakeConfig(event);
        }

        @SubscribeEvent
        public static void onReloadConfig(final ModConfigEvent.Reloading event) {
            bakeConfig(event);
        }

        private static void bakeConfig(final ModConfigEvent event) {
            if (event.getConfig().getSpec() == EmptyHand.CONFIG_SPEC) {
                EmptyHand.CONFIG.bake();
            } else if (event.getConfig().getSpec() == EmptyHand.SYNCED_CONFIG_SPEC) {
                EmptyHand.SYNCED_CONFIG.bake();
            }
        }
    }

    @EventBusSubscriber(modid = EmptyHand.MOD_ID)
    public static final class GameHandler {

        @SubscribeEvent
        public static void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
            if (event.getEntity() instanceof ServerPlayer player) {
                EmptyHandData.syncDataWithClient(player);
                EmptyHandData.sendTutorialMessage(player);
            }
        }

        // The client creates a new player entity on respawn and dimension change, so the data must be re-sent.
        // (Copying the data to the new server-side player is handled by the attachment type: copyOnDeath)

        @SubscribeEvent
        public static void onPlayerRespawn(final PlayerEvent.PlayerRespawnEvent event) {
            if (event.getEntity() instanceof ServerPlayer player) {
                EmptyHandData.syncDataWithClient(player);
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimension(final PlayerEvent.PlayerChangedDimensionEvent event) {
            if (event.getEntity() instanceof ServerPlayer player) {
                EmptyHandData.syncDataWithClient(player);
            }
        }

        @SubscribeEvent(priority = EventPriority.LOW)
        public static void onPlayerDeath(final LivingDeathEvent event) {
            if (event.getEntity() instanceof ServerPlayer player) {
                final StoredItems data = EmptyHandData.get(player);
                // check gamerule
                if (!player.level().getGameRules().get(GameRules.KEEP_INVENTORY)) {
                    // drop items
                    for (int i = 0, n = data.getInventory().getContainerSize(); i < n; ++i) {
                        ItemStack itemstack = data.getInventory().removeItemNoUpdate(i);
                        // scatter the item like vanilla death drops (null if the stack is empty)
                        ItemEntity drop = player.createItemStackToDrop(itemstack, true, false);
                        if (drop != null) {
                            player.level().addFreshEntity(drop);
                        }
                    }
                }
                // sync data
                EmptyHandData.syncDataWithClient(player);
            }
        }

        @SubscribeEvent
        public static void onSwapHands(final LivingSwapItemsEvent.Hands event) {
            if (event.getEntity() instanceof Player player) {
                // an item would land in a locked off hand slot, or in the locked main hand slot
                final boolean intoOffHand = !event.getItemSwappedToOffHand().isEmpty()
                        && EmptyHandData.isSlotLocked(player, Inventory.SLOT_OFFHAND);
                final boolean intoMainHand = !event.getItemSwappedToMainHand().isEmpty()
                        && EmptyHandData.isSlotLocked(player, player.getInventory().getSelectedSlot());
                if (intoOffHand || intoMainHand) {
                    event.setCanceled(true);
                }
            }
        }
    }
}
