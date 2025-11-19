package cobalt;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CobaltMod implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("cobalt");

    @Override
    public void onInitialize() {
        LOGGER.info("Hello Fabric world!");
        UpdateChecker.checkForUpdates();
    }
}
