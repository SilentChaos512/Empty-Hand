package net.silentchaos512.emptyhand.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.INBTSerializable;
import org.jetbrains.annotations.UnknownNullability;

/**
 * Per-player data attachment holding the items stored by Empty Hand.
 */
public class StoredItems implements INBTSerializable<CompoundTag> {

    public static final int SIZE = 2;
    public static final int TUTORIAL_STAGES = 2;

    private static final String KEY_INVENTORY = "Items";
    private static final String KEY_SLOT = "Slot";
    private static final String KEY_LOCKED_SLOT = "LockedSlot";
    private static final String KEY_TUTORIAL_STAGE = "Tutorial";

    private final Container inventory = new SimpleContainer(SIZE);
    private int tutorialStage;
    private int lockedSlot = -1;

    public int getTutorialStage() {
        return tutorialStage;
    }

    public void setTutorialStage(int stage) {
        this.tutorialStage = stage;
    }

    public Container getInventory() {
        return inventory;
    }

    public int getLockedSlot() {
        return lockedSlot;
    }

    public void setLockedSlot(int lockedSlot) {
        this.lockedSlot = lockedSlot;
    }

    public void clearLockedSlot() {
        setLockedSlot(-1);
    }

    public void setItem(int slot, ItemStack itemStack) {
        inventory.setItem(slot, itemStack);
        inventory.setChanged();
    }

    public ItemStack getItem(int slot) {
        return inventory.getItem(slot);
    }

    public void setItem(InteractionHand hand, ItemStack itemStack) {
        setItem(hand.ordinal(), itemStack);
    }

    public ItemStack getItem(InteractionHand hand) {
        return getItem(hand.ordinal());
    }

    public NonNullList<ItemStack> toList() {
        final NonNullList<ItemStack> items = NonNullList.withSize(inventory.getContainerSize(), ItemStack.EMPTY);
        for (int i = 0; i < items.size(); i++) {
            items.set(i, getItem(i));
        }
        return items;
    }

    @Override
    public @UnknownNullability CompoundTag serializeNBT(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        ListTag listNBT = new ListTag();
        // write inventory slots to NBT
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (!stack.isEmpty()) {
                CompoundTag slotNBT = new CompoundTag();
                slotNBT.putByte(KEY_SLOT, (byte) i);
                listNBT.add(stack.save(provider, slotNBT));
            }
        }
        tag.put(KEY_INVENTORY, listNBT);
        tag.putInt(KEY_TUTORIAL_STAGE, tutorialStage);
        tag.putInt(KEY_LOCKED_SLOT, lockedSlot);
        return tag;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag tag) {
        inventory.clearContent();
        final ListTag list = tag.getList(KEY_INVENTORY, Tag.TAG_COMPOUND);
        // read inventory slots from NBT
        for (int i = 0; i < list.size(); i++) {
            CompoundTag slotNBT = list.getCompound(i);
            int slotNum = slotNBT.getByte(KEY_SLOT) & 0xFF;
            if (slotNum < inventory.getContainerSize()) {
                inventory.setItem(slotNum, ItemStack.parseOptional(provider, slotNBT));
            }
        }
        tutorialStage = tag.getInt(KEY_TUTORIAL_STAGE);
        lockedSlot = tag.getInt(KEY_LOCKED_SLOT);
    }
}
