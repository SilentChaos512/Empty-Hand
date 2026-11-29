package net.silentchaos512.emptyhand.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.silentchaos512.emptyhand.EmptyHand;
import net.silentchaos512.emptyhand.client.EmptyHandClientEvents;

@EventBusSubscriber(modid = EmptyHand.MOD_ID)
public final class EmptyHandNetwork {

    private static final String PROTOCOL_VERSION = "2";

    private EmptyHandNetwork() {
    }

    @SubscribeEvent
    public static void register(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);
        registrar.playToServer(EmptyHandRequestPayload.TYPE, EmptyHandRequestPayload.STREAM_CODEC, EmptyHandRequestPayload::handle);
        registrar.playToClient(TutorialMessagePayload.TYPE, TutorialMessagePayload.STREAM_CODEC, EmptyHandNetwork::handleTutorialMessage);
        registrar.playToClient(SyncStoredItemsPayload.TYPE, SyncStoredItemsPayload.STREAM_CODEC, EmptyHandNetwork::handleSyncStoredItems);
    }

    // Client-bound handlers delegate to the client class; it is only loaded when one of these runs on the client.

    private static void handleTutorialMessage(final TutorialMessagePayload payload, final IPayloadContext context) {
        EmptyHandClientEvents.sendTutorialMessage(payload.index());
    }

    private static void handleSyncStoredItems(final SyncStoredItemsPayload payload, final IPayloadContext context) {
        EmptyHandClientEvents.syncStoredItems(payload.items(), payload.lockedSlot(), payload.tutorialStage());
    }
}
