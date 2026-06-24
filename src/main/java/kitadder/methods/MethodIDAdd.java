package kitadder.methods;

import java.util.List;
import kitadder.KitAdder;
import kitadder.KitConfig;
import kitadder.KitStorage;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;

public class MethodIDAdd extends KitAdder {
   public static void IDAdd(String kitName, Material material, int quantity) {
      String flat = material.getKey().toString() + " " + quantity;
      KitConfig.KitFile kf = KitConfig.getKitFile(kitName);
      FileConfiguration config = kf.load();

      List<String> items = config.getStringList("kits." + kitName + ".items");
      items.add(flat);
      config.set("kits." + kitName + ".items", items);

      KitConfig.save(kf.file, config);
      KitStorage.addItem(kitName, new org.bukkit.inventory.ItemStack(material, quantity));
      KitConfig.reloadEssentials();
   }
}
