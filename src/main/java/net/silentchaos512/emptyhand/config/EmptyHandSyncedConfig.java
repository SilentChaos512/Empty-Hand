package net.silentchaos512.emptyhand.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Gameplay settings, controlled by the server and synced to clients.
 */
public class EmptyHandSyncedConfig {

    private final ModConfigSpec.BooleanValue LOCK_MAIN_HAND_SLOT;
    private boolean lockMainHandSlot = true;

    private final ModConfigSpec.BooleanValue LOCK_OFF_HAND_SLOT;
    private boolean lockOffHandSlot = true;

    public EmptyHandSyncedConfig(final ModConfigSpec.Builder builder) {
        builder.push("slot_locking");
        LOCK_MAIN_HAND_SLOT = builder
                .comment("While a main hand item is stored, keep items out of the hotbar slot it was taken from",
                        "(item pickups and inventory screens), so the slot is free when the item is swapped back.")
                .define("lock_main_hand_slot", true);
        LOCK_OFF_HAND_SLOT = builder
                .comment("While an off hand item is stored, keep items out of the off hand slot",
                        "(inventory screens and the swap hands key), so the slot is free when the item is swapped back.")
                .define("lock_off_hand_slot", true);
        builder.pop();
    }

    public void bake() {
        lockMainHandSlot = LOCK_MAIN_HAND_SLOT.get();
        lockOffHandSlot = LOCK_OFF_HAND_SLOT.get();
    }

    public boolean lockMainHandSlot() {
        return lockMainHandSlot;
    }

    public boolean lockOffHandSlot() {
        return lockOffHandSlot;
    }
}
