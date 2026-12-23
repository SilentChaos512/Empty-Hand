package net.silentchaos512.emptyhand.mixin;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.silentchaos512.emptyhand.EmptyHandData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Stops items from being placed in a locked slot through inventory screens (clicking and shift-clicking).
 */
@Mixin(Slot.class)
public abstract class SlotMixin {

    @Shadow
    @Final
    public Container container;

    @Shadow
    public abstract int getContainerSlot();

    @Inject(method = "mayPlace", at = @At("HEAD"), cancellable = true)
    private void emptyhand$blockLockedSlot(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        if (this.container instanceof Inventory inventory && EmptyHandData.isSlotLocked(inventory.player, this.getContainerSlot())) {
            cir.setReturnValue(false);
        }
    }
}
