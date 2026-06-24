package kitadder.methods;

import java.io.File;
import kitadder.KitConfig;
import kitadder.KitStorage;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class MethodDelete {
   public static void deleteKit(String kitName) {
      try {
         KitStorage.deleteItems(kitName);

         for (File file : new File[]{KitConfig.getKitsFile(), KitConfig.getConfigFile()}) {
            if (file.exists()) {
               FileConfiguration config = YamlConfiguration.loadConfiguration(file);
               if (config.contains("kits." + kitName)) {
                  config.set("kits." + kitName, null);
                  config.save(file);
               }
            }
         }

         KitConfig.reloadEssentials();
         Bukkit.getLogger().info("[KitAdder] Deleted kit: " + kitName);
      } catch (Exception e) {
         Bukkit.getLogger().severe("[KitAdder] Failed to delete kit " + kitName + ": " + e.getMessage());
      }
   }
}
