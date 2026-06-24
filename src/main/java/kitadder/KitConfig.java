package kitadder;

import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class KitConfig {
    private static final File ESSENTIALS_FOLDER = new File("plugins" + File.separator + "Essentials");
    private static final File CONFIG_FILE = new File(ESSENTIALS_FOLDER, "config.yml");
    private static final File KITS_FILE = new File(ESSENTIALS_FOLDER, "kits.yml");

    public static long getDelay(String kitName) {
        YamlConfiguration kits = YamlConfiguration.loadConfiguration(KITS_FILE);
        long delay = kits.getLong("kits." + kitName + ".delay", -1);
        if (delay < 0) {
            FileConfiguration config = YamlConfiguration.loadConfiguration(CONFIG_FILE);
            delay = config.getLong("kits." + kitName + ".delay", 0);
        }
        return delay;
    }

    public static boolean kitExists(String kitName) {
        FileConfiguration config = YamlConfiguration.loadConfiguration(CONFIG_FILE);
        if (config.getConfigurationSection("kits." + kitName) != null) return true;
        if (KITS_FILE.exists()) {
            FileConfiguration kits = YamlConfiguration.loadConfiguration(KITS_FILE);
            return kits.getConfigurationSection("kits." + kitName) != null;
        }
        return false;
    }

    public static KitFile getKitFile(String kitName) {
        if (KITS_FILE.exists()) {
            FileConfiguration kits = YamlConfiguration.loadConfiguration(KITS_FILE);
            if (kits.getConfigurationSection("kits." + kitName) != null) {
                return new KitFile(KITS_FILE, kits);
            }
        }
        FileConfiguration config = YamlConfiguration.loadConfiguration(CONFIG_FILE);
        if (config.getConfigurationSection("kits." + kitName) != null) {
            return new KitFile(CONFIG_FILE, config);
        }
        return new KitFile(KITS_FILE.exists() ? KITS_FILE : CONFIG_FILE, null);
    }

    public static void save(File file, FileConfiguration config) {
        try {
            config.save(file);
            config.load(file);
        } catch (Exception e) {
            org.bukkit.Bukkit.getLogger().log(java.util.logging.Level.SEVERE, "Failed to save " + file.getName(), e);
        }
    }

    public static File getConfigFile() {
        return CONFIG_FILE;
    }

    public static File getKitsFile() {
        return KITS_FILE;
    }

    public static void reloadEssentials() {
        org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), "essentials reload");
    }

    public static class KitFile {
        public final File file;
        public final FileConfiguration config;

        KitFile(File file, FileConfiguration config) {
            this.file = file;
            this.config = config;
        }

        public FileConfiguration load() {
            return YamlConfiguration.loadConfiguration(file);
        }
    }
}
