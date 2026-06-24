package kitadder.methods;

import kitadder.KitAdder;
import kitadder.KitConfig;
import kitadder.KitStorage;
import org.bukkit.configuration.file.FileConfiguration;

public class MethodRename extends KitAdder {
   public static void renameKit(String oldKit, String newKit) {
      KitConfig.KitFile kf = KitConfig.getKitFile(oldKit);
      FileConfiguration config = kf.load();
      config.set("kits." + newKit, config.getConfigurationSection("kits." + oldKit));
      config.set("kits." + oldKit, null);

      KitConfig.save(kf.file, config);
      KitStorage.renameItems(oldKit, newKit);
      KitConfig.reloadEssentials();
   }
}
