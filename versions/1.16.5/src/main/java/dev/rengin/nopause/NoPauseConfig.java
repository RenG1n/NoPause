package dev.rengin.nopause;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.options.GameOptions;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class NoPauseConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nopause.properties");
    private static boolean enabled = true;
    private static boolean originalCaptured = false;
    private static boolean originalPauseOnLostFocus = true;

    private NoPauseConfig() { }

    public static void load() {
        Properties properties = new Properties();
        if (Files.exists(FILE)) {
            try (Reader reader = Files.newBufferedReader(FILE)) {
                properties.load(reader);
                enabled = Boolean.parseBoolean(properties.getProperty("enabled", "true"));
                if (properties.containsKey("vanillaPauseOnLostFocus")) {
                    originalPauseOnLostFocus = Boolean.parseBoolean(properties.getProperty("vanillaPauseOnLostFocus"));
                    originalCaptured = true;
                }
            } catch (IOException ignored) {
                enabled = true;
            }
        }
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void toggle() {
        enabled = !enabled;
        save();
    }

    public static void apply(GameOptions options) {
        if (!originalCaptured) {
            originalPauseOnLostFocus = options.pauseOnLostFocus;
            originalCaptured = true;
            save();
        }
        options.pauseOnLostFocus = enabled ? false : originalPauseOnLostFocus;
    }

    private static void save() {
        Properties properties = new Properties();
        properties.setProperty("enabled", Boolean.toString(enabled));
        if (originalCaptured) {
            properties.setProperty("vanillaPauseOnLostFocus", Boolean.toString(originalPauseOnLostFocus));
        }
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                properties.store(writer, "NoPause configuration");
            }
        } catch (IOException ignored) {
            // The mod remains usable for this session if the config cannot be written.
        }
    }
}
