package kitadder;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.Properties;

public class EssentialsMessages {
    private static String cooldownPattern = "§cYou must wait {0} before using this kit again!";

    public static void init(File essentialsFolder) {
        File configFile = new File(essentialsFolder, "config.yml");
        org.bukkit.configuration.file.YamlConfiguration config =
            org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(configFile);

        String locale = config.getString("locale", "");
        if (locale.isEmpty() || locale.equals("default")) {
            locale = java.util.Locale.getDefault().getLanguage();
        }

        File msgFile = findMessagesFile(essentialsFolder, locale);
        if (msgFile == null) return;

        Properties props = new Properties();
        try (InputStreamReader r = new InputStreamReader(new FileInputStream(msgFile), StandardCharsets.UTF_8)) {
            props.load(r);
            String raw = props.getProperty("kitTimed");
            if (raw != null) {
                cooldownPattern = raw.replace('&', '\u00A7');
            }
        } catch (Exception e) {
            org.bukkit.Bukkit.getLogger().warning("[KitAdder] Could not load Essentials messages: " + e.getMessage());
        }
    }

    private static File findMessagesFile(File folder, String locale) {
        String[] candidates = {
            "messages_" + locale + ".properties",
            "messages_" + locale.split("_")[0] + ".properties",
            "messages_" + locale.split("-")[0] + ".properties",
            "messages.properties"
        };
        for (String name : candidates) {
            File f = new File(folder, name);
            if (f.exists()) return f;
        }
        return null;
    }

    public static String formatCooldown(long seconds) {
        long h = seconds / 3600;
        long m = (seconds % 3600) / 60;
        long s = seconds % 60;

        String timeStr;
        if (h > 0) {
            timeStr = h + "h " + m + "m " + s + "s";
        } else if (m > 0) {
            timeStr = m + "m " + s + "s";
        } else {
            timeStr = s + "s";
        }
        return MessageFormat.format(cooldownPattern, timeStr);
    }
}
