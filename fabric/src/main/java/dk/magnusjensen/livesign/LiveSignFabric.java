package dk.magnusjensen.livesign;

import dk.magnusjensen.livesign.network.ServerboundSignUpdateTextPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class LiveSignFabric implements ModInitializer {
    
    @Override
    public void onInitialize() {
        CommonClass.init();

        PayloadTypeRegistry.serverboundPlay().register(ServerboundSignUpdateTextPacket.TYPE, ServerboundSignUpdateTextPacket.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(ServerboundSignUpdateTextPacket.TYPE, (payload, context) -> {
            CommonClass.handleSignTextUpdate(context.player(), payload);
        });
    }
}
