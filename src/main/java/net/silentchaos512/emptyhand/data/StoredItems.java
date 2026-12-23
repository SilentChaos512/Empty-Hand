package net.silentchaos512.emptyhand.data;

import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

/**
 * Per-player data attachment holding the items stored by Empty Hand.
 */
public class StoredItems implements ValueIOSerializable {

    public static final int SIZE = 2;
    public static final int TUTORIAL_STAGES = 2;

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
    public void serialize(ValueOutput output) {
        ContainerHelper.saveAllItems(output, toList());
        output.putInt(KEY_TUTORIAL_STAGE, tutorialStage);
        output.putInt(KEY_LOCKED_SLOT, lockedSlot);
    }

    @Override
    public void deserialize(ValueInput input) {
        final NonNullList<ItemStack> items = NonNullList.withSize(inventory.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, items);
        for (int i = 0; i < items.size(); i++) {
            inventory.setItem(i, items.get(i));
        }
        tutorialStage = input.getIntOr(KEY_TUTORIAL_STAGE, 0);
        lockedSlot = input.getIntOr(KEY_LOCKED_SLOT, -1);
    }
}
