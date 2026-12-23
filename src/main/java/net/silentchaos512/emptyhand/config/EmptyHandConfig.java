package net.silentchaos512.emptyhand.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.silentchaos512.emptyhand.client.HudAnchor;

public class EmptyHandConfig {

    private final ModConfigSpec.IntValue HUD_OFFSET_X;
    private int hudOffsetX;

    private final ModConfigSpec.IntValue HUD_OFFSET_Y;
    private int hudOffsetY;

    private final ModConfigSpec.BooleanValue SHOW_LOCKED_SLOTS;
    private boolean showLockedSlots;

    private final ModConfigSpec.BooleanValue SHOW_TUTORIAL;
    private boolean showTutorial;

    private final ModConfigSpec.EnumValue<HudAnchor> HUD_ANCHOR;
    private HudAnchor hudAnchor;

    public EmptyHandConfig(final ModConfigSpec.Builder builder) {
        builder.push("hud");
        HUD_ANCHOR = builder.comment("Anchor position for HUD elements").defineEnum("anchor", HudAnchor.BOTTOM_MIDDLE);
        HUD_OFFSET_X = builder.comment("HUD position X offset").defineInRange("offset_x", 124, -4000, 4000);
        HUD_OFFSET_Y = builder.comment("HUD position Y offset").defineInRange("offset_y", -19, -4000, 4000);
        SHOW_LOCKED_SLOTS = builder.comment("Mark locked slots with a red X on the hotbar and in inventory screens").define("show_locked_slots", true);
        builder.pop();
        builder.push("tutorial");
        SHOW_TUTORIAL = builder.comment("Show the tutorial messages in chat for new worlds until the tutorial is completed.").define("show_tutorial", true);

        builder.pop();
    }

    /**
     * Helper method to read config values to fields.
     * This allows us to skip several config lookups
     * in the background when we want to query a value.
     */
    public void bake() {
        // hud
        hudAnchor = HUD_ANCHOR.get();
        hudOffsetX = HUD_OFFSET_X.get();
        hudOffsetY = HUD_OFFSET_Y.get();
        showLockedSlots = SHOW_LOCKED_SLOTS.get();
        // tutorial
        showTutorial = SHOW_TUTORIAL.get();
    }

    public int getHudOffsetX() {
        return hudOffsetX;
    }

    public int getHudOffsetY() {
        return hudOffsetY;
    }

    public boolean showLockedSlots() {
        return showLockedSlots;
    }

    public boolean showTutorial() {
        return showTutorial;
    }

    public HudAnchor getHudAnchor() {
        return hudAnchor;
    }
}
