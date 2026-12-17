package dev.axedouble;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("axedouble.txt");
    public static boolean enabled = load();

    private static boolean load() {
        try {
            return !Files.exists(FILE) || Boolean.parseBoolean(Files.readString(FILE).trim());
        } catch (IOException e) {
            return false;
        }
    }

    public static void save() {
        try {
            Files.writeString(FILE, Boolean.toString(enabled));
        } catch (IOException e) {
            System.err.println("Could not save axedouble config: " + e);
        }
    }
}
