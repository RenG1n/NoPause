package dev.rengin.nopause;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class NoPauseConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nopause.properties");
    private static boolean enabled = true;
    private NoPauseConfig() { }
    public static void load() {
        Properties p = new Properties();
        if (Files.exists(FILE)) {
            try (Reader r = Files.newBufferedReader(FILE)) { p.load(r); enabled = Boolean.parseBoolean(p.getProperty("enabled", "true")); }
            catch (IOException ignored) { enabled = true; }
        } else save();
    }
    public static boolean isEnabled() { return enabled; }
    public static void toggle() { enabled = !enabled; save(); }
    private static void save() {
        Properties p = new Properties(); p.setProperty("enabled", Boolean.toString(enabled));
        try { Files.createDirectories(FILE.getParent()); try (Writer w = Files.newBufferedWriter(FILE)) { p.store(w, "NoPause configuration"); } }
        catch (IOException ignored) { }
    }
}
