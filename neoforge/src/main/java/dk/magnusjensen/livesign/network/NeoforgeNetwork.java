package dk.magnusjensen.livesign.network;

import dk.magnusjensen.livesign.CommonClass;
import dk.magnusjensen.livesign.Constants;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class NeoforgeNetwork {
    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(ServerboundSignUpdateTextPacket.TYPE, ServerboundSignUpdateTextPacket.STREAM_CODEC, (serverboundSignUpdateTextPacket, iPayloadContext) -> {
            if (!(iPayloadContext.player() instanceof ServerPlayer serverPlayer)) {
                return;
            }
            CommonClass.handleSignTextUpdate(serverPlayer, serverboundSignUpdateTextPacket);
        });
    }
}
