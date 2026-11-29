package net.silentchaos512.emptyhand.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.util.Lazy;

public final class KeyTracker {

    public static final String KEY_EMPTY_HAND = "key.emptyHand";

    public static final Lazy<KeyMapping> EMPTY_HAND = Lazy.of(() -> new KeyMapping(
            KEY_EMPTY_HAND,
            KeyConflictContext.IN_GAME,
            InputConstants.getKey("key.keyboard.grave.accent"),
            KeyMapping.CATEGORY_INVENTORY
    ));

    private KeyTracker() {
    }
}
