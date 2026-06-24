package kitadder;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import org.bukkit.configuration.file.YamlConfiguration;

public class Lang {
    private static YamlConfiguration lang;
    private static String locale;

    public static void init(File dataFolder) {
        File configFile = new File(dataFolder, "config.yml");
        YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);
        if (!config.contains("lang")) {
            config.set("lang", "fr");
            try { config.save(configFile); } catch (IOException e) { }
        }
        locale = config.getString("lang", "fr");

        File langFile = new File(dataFolder, "lang.yml");
        if (!langFile.exists()) {
            try (InputStream in = KitAdder.class.getResourceAsStream("/lang.yml")) {
                if (in != null) Files.copy(in, langFile.toPath());
            } catch (IOException e) {
                org.bukkit.Bukkit.getLogger().warning("[KitAdder] Could not save default lang.yml");
            }
        }
        lang = YamlConfiguration.loadConfiguration(langFile);
    }

    public static String get(String key) {
        String msg = lang.getString(locale + "." + key);
        if (msg == null) msg = lang.getString("fr." + key);
        if (msg == null) msg = "§cMissing lang key: " + key;
        return msg;
    }
}
