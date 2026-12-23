package net.silentchaos512.emptyhand.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.silentchaos512.emptyhand.EmptyHand;
import net.silentchaos512.emptyhand.EmptyHandData;

/**
 * Marks the slots locked by Empty Hand, on the hotbar and in inventory screens.
 */
public final class LockedSlotRenderer {

    private static final ResourceLocation LOCKED_SLOT_SPRITE = EmptyHand.id("locked_slot");
    private static final ResourceLocation OFFHAND_LEFT_SPRITE = ResourceLocation.withDefaultNamespace("hud/hotbar_offhand_left");
    private static final ResourceLocation OFFHAND_RIGHT_SPRITE = ResourceLocation.withDefaultNamespace("hud/hotbar_offhand_right");

    private LockedSlotRenderer() {
    }

    static void renderHotbar(final GuiGraphics graphics, final DeltaTracker deltaTracker) {
        final Minecraft mc = Minecraft.getInstance();
        final LocalPlayer player = mc.player;
        if (player == null || !EmptyHand.CONFIG.showLockedSlots() || mc.options.hideGui || player.isSpectator()) {
            return;
        }
        // positions match the vanilla hotbar
        final int center = graphics.guiWidth() / 2;
        final int y = graphics.guiHeight() - 19;
        for (int i = 0; i < Inventory.getSelectionSize(); i++) {
            if (EmptyHandData.isSlotLocked(player, i)) {
                renderMarker(graphics, center - 88 + i * 20, y);
            }
        }
        if (EmptyHandData.isSlotLocked(player, Inventory.SLOT_OFFHAND)) {
            final boolean leftSide = player.getMainArm() == HumanoidArm.RIGHT;
            // vanilla only draws the off hand slot when there is an item in it
            if (player.getOffhandItem().isEmpty()) {
                RenderSystem.enableBlend();
                graphics.blitSprite(leftSide ? OFFHAND_LEFT_SPRITE : OFFHAND_RIGHT_SPRITE,
                        leftSide ? center - 120 : center + 91, graphics.guiHeight() - 23, 29, 24);
                RenderSystem.disableBlend();
            }
            renderMarker(graphics, leftSide ? center - 117 : center + 101, y);
        }
    }

    /**
     * Expects the pose to be at the top left corner of the screen, as it is for the foreground render event.
     */
    static void renderScreen(final GuiGraphics graphics, final AbstractContainerScreen<?> screen) {
        final LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || !EmptyHand.CONFIG.showLockedSlots()) {
            return;
        }
        final boolean creativeInventory = screen instanceof CreativeModeInventoryScreen creative && creative.isInventoryOpen();
        for (final Slot slot : screen.getMenu().slots) {
            if (slot.isActive() && slot.container == player.getInventory()) {
                // the creative inventory tab wraps the slots of the inventory menu, and its wrappers return the menu's slot index
                final int inventorySlot = creativeInventory
                        ? player.inventoryMenu.getSlot(slot.getContainerSlot()).getContainerSlot()
                        : slot.getContainerSlot();
                if (EmptyHandData.isSlotLocked(player, inventorySlot)) {
                    renderMarker(graphics, slot.x, slot.y);
                }
            }
        }
    }

    private static void renderMarker(final GuiGraphics graphics, final int x, final int y) {
        RenderSystem.enableBlend();
        graphics.blitSprite(LOCKED_SLOT_SPRITE, x, y, 16, 16);
        RenderSystem.disableBlend();
    }
}
