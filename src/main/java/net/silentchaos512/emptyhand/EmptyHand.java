package net.silentchaos512.emptyhand;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.silentchaos512.emptyhand.config.EmptyHandConfig;
import net.silentchaos512.emptyhand.config.EmptyHandServerConfig;
import net.silentchaos512.emptyhand.data.StoredItems;

import java.util.function.Supplier;

@Mod(EmptyHand.MOD_ID)
public class EmptyHand {

    public static final String MOD_ID = "emptyhand";

    // create client config
    private static final ModConfigSpec.Builder CONFIG_BUILDER = new ModConfigSpec.Builder();
    public static final EmptyHandConfig CONFIG = new EmptyHandConfig(CONFIG_BUILDER);
    public static final ModConfigSpec CONFIG_SPEC = CONFIG_BUILDER.build();

    // create gameplay config (set by the server, synced to clients)
    private static final ModConfigSpec.Builder SERVER_CONFIG_BUILDER = new ModConfigSpec.Builder();
    public static final EmptyHandServerConfig SERVER_CONFIG = new EmptyHandServerConfig(SERVER_CONFIG_BUILDER);
    public static final ModConfigSpec SERVER_CONFIG_SPEC = SERVER_CONFIG_BUILDER.build();

    // create data attachment (replaces the old Forge capability)
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MOD_ID);

    public static final Supplier<AttachmentType<StoredItems>> STORED_ITEMS = ATTACHMENT_TYPES.register("stored_items",
            () -> AttachmentType.serializable(StoredItems::new).copyOnDeath().build());

    public EmptyHand(IEventBus modEventBus, ModContainer modContainer) {
        // register config
        modContainer.registerConfig(ModConfig.Type.CLIENT, CONFIG_SPEC);
        modContainer.registerConfig(ModConfig.Type.SERVER, SERVER_CONFIG_SPEC);
        // register data attachments
        ATTACHMENT_TYPES.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
