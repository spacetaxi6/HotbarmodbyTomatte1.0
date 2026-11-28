package de.crystalf;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Speichert, ob die Mod an oder aus ist (config/crystalf-offhand.properties). */
public final class CrystalFConfig {

    private static final Path FILE =
            FabricLoader.getInstance().getConfigDir().resolve("crystalf-offhand.properties");

    private static boolean enabled = true;

    static {
        load();
    }

    private CrystalFConfig() {
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        save();
    }

    private static void load() {
        if (!Files.exists(FILE)) {
            return;
        }
        try (Reader reader = Files.newBufferedReader(FILE)) {
            Properties props = new Properties();
            props.load(reader);
            enabled = Boolean.parseBoolean(props.getProperty("enabled", "true"));
        } catch (IOException ignored) {
            // Bei Fehlern: Standardwert (an)
        }
    }

    private static void save() {
        try (Writer writer = Files.newBufferedWriter(FILE)) {
            Properties props = new Properties();
            props.setProperty("enabled", Boolean.toString(enabled));
            props.store(writer, "Crystal F Offhand");
        } catch (IOException ignored) {
            // Speichern nicht moeglich: Einstellung gilt nur bis zum Neustart
        }
    }
}
