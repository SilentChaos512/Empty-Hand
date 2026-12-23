package net.silentchaos512.emptyhand.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Tuple;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ContainerScreenEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.network.PacketDistributor;
import net.silentchaos512.emptyhand.EmptyHand;
import net.silentchaos512.emptyhand.EmptyHandData;
import net.silentchaos512.emptyhand.data.StoredItems;
import net.silentchaos512.emptyhand.network.EmptyHandRequestPayload;

import java.util.List;

public final class EmptyHandClientEvents {

    private EmptyHandClientEvents() {
    }

    @EventBusSubscriber(modid = EmptyHand.MOD_ID, value = Dist.CLIENT)
    public static final class ModHandler {

        @SubscribeEvent
        public static void onRegisterKeyMappings(final RegisterKeyMappingsEvent event) {
            event.register(KeyTracker.EMPTY_HAND.get());
        }

        @SubscribeEvent
        public static void onRegisterGuiLayers(final RegisterGuiLayersEvent event) {
            event.registerAbove(VanillaGuiLayers.HOTBAR, EmptyHand.id("stored_items"), EmptyHandClientEvents::renderStoredItems);
            event.registerAbove(VanillaGuiLayers.HOTBAR, EmptyHand.id("locked_slots"), LockedSlotRenderer::renderHotbar);
        }
    }

    @EventBusSubscriber(modid = EmptyHand.MOD_ID, value = Dist.CLIENT)
    public static final class GameHandler {

        @SubscribeEvent
        public static void onRenderScreenForeground(final ContainerScreenEvent.Render.Foreground event) {
            LockedSlotRenderer.renderScreen(event.getGuiGraphics(), event.getContainerScreen());
        }

        @SubscribeEvent
        public static void onClientTick(final ClientTickEvent.Post event) {
            final LocalPlayer player = Minecraft.getInstance().player;
            while (KeyTracker.EMPTY_HAND.get().consumeClick()) {
                if (player != null) {
                    EmptyHandData.processEmptyHandRequest(player);
                    PacketDistributor.sendToServer(EmptyHandRequestPayload.INSTANCE);
                }
            }
        }
    }

    private static void renderStoredItems(final GuiGraphics graphics, final DeltaTracker deltaTracker) {
        final Minecraft mc = Minecraft.getInstance();
        final LocalPlayer player = mc.player;
        if (player == null || mc.options.hideGui || player.isSpectator()) {
            return;
        }
        // determine the items to render
        final StoredItems storedItems = EmptyHandData.get(player);
        final ItemStack mainhand = storedItems.getItem(InteractionHand.MAIN_HAND);
        final ItemStack offhand = storedItems.getItem(InteractionHand.OFF_HAND);
        // do not render when there are no items
        if (mainhand.isEmpty() && offhand.isEmpty()) {
            return;
        }
        // determine render position
        final Tuple<Integer, Integer> offset = EmptyHand.CONFIG.getHudAnchor().getWithOffset(graphics.guiWidth(), graphics.guiHeight(), EmptyHand.CONFIG.getHudOffsetX(), EmptyHand.CONFIG.getHudOffsetY());
        final int renderX = offset.getA();
        final int renderY = offset.getB();
        // render the items
        renderItem(graphics, mc, mainhand, renderX - 8, renderY);
        renderItem(graphics, mc, offhand, renderX + 8, renderY);
    }

    private static void renderItem(final GuiGraphics graphics, final Minecraft mc, final ItemStack stack, final int x, final int y) {
        graphics.renderItem(stack, x, y);
        graphics.renderItemDecorations(mc.font, stack, x, y);
    }

    public static void sendTutorialMessage(int index) {
        if (!EmptyHand.CONFIG.showTutorial()) {
            return;
        }
        final LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        // construct message
        final MutableComponent message = Component.translatable("misc.emptyhand.tutorial.prefix").withStyle(ChatFormatting.YELLOW)
                .append(" ")
                .append(Component.translatable("misc.emptyhand.tutorial" + index, KeyTracker.EMPTY_HAND.get().getTranslatedKeyMessage()).withStyle(ChatFormatting.WHITE));
        // send message to player
        player.displayClientMessage(message, false);
    }

    public static void syncStoredItems(final List<ItemStack> items, final int lockedSlot, final int tutorialStage) {
        final LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        final StoredItems data = EmptyHandData.get(player);
        // update items
        for (int i = 0, n = Math.min(items.size(), data.getInventory().getContainerSize()); i < n; i++) {
            data.setItem(i, items.get(i));
        }
        // update locked slot and tutorial stage
        data.setLockedSlot(lockedSlot);
        data.setTutorialStage(tutorialStage);
    }
}
