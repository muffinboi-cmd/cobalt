package cobalt;

import cobalt.payload.BlockEntitySyncPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener; // This import is no longer needed but may cause error if removed now.

public class ClientPacketHandler {

    public static void register() {
        ClientPlayNetworking.registerGlobalReceiver(BlockEntitySyncPayload.TYPE, ClientPacketHandler::onBlockEntitySync);
    }

    private static void onBlockEntitySync(BlockEntitySyncPayload payload, ClientPlayNetworking.Context context) {
        context.client().execute(() -> {
            // TODO: Handle the block entity update on the client
        });
    }
}
