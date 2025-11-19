package cobalt;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class UpdateChecker {

    private static final Logger LOGGER = LoggerFactory.getLogger("Cobalt");

    public static void checkForUpdates() {
        new Thread(() -> {
            try {
                String apiUrl = FabricLoader.getInstance().getModContainer("cobalt")
                        .orElseThrow(() -> new IllegalStateException("Could not find mod container for cobalt"))
                        .getMetadata().getCustomValue("cobalt_update_api").getAsString();

                URL url = new URL(apiUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.connect();

                int responseCode = connection.getResponseCode();
                if (responseCode == 200) {
                    JsonObject release = JsonParser.parseReader(new InputStreamReader(connection.getInputStream())).getAsJsonObject();
                    String latestVersion = release.get("tag_name").getAsString();
                    String currentVersion = FabricLoader.getInstance().getModContainer("cobalt")
                            .orElseThrow(() -> new IllegalStateException("Could not find mod container for cobalt"))
                            .getMetadata().getVersion().getFriendlyString();

                    if (latestVersion.startsWith("v")) {
                        latestVersion = latestVersion.substring(1);
                    }

                    if (!latestVersion.equals(currentVersion)) {
                        LOGGER.warn("A new version of Cobalt is available: " + latestVersion + " (You are using " + currentVersion + ")");
                    }
                }
            } catch (Exception e) {
                LOGGER.error("Failed to check for updates", e);
            }
        }).start();
    }
}
