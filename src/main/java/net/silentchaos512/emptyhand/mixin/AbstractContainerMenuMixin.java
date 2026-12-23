package net.silentchaos512.emptyhand.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.silentchaos512.emptyhand.EmptyHandData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Stops the hotbar number keys (and the swap hands key) in inventory screens from moving an item into a locked slot.
 */
@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin {

    @Inject(method = "doClick", at = @At("HEAD"), cancellable = true)
    private void emptyhand$blockSwapIntoLockedSlot(int slotIndex, int buttonNum, ContainerInput containerInput, Player player, CallbackInfo ci) {
        // for SWAP, buttonNum is the player inventory slot (0-8 for the hotbar, 40 for the off hand)
        if (containerInput == ContainerInput.SWAP && EmptyHandData.isSlotLocked(player, buttonNum)) {
            ci.cancel();
        }
    }
}
