package cobalt;

import net.fabricmc.api.ClientModInitializer;

public class CobaltClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPacketHandler.register();
    }
}
