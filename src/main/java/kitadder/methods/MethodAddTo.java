package kitadder.methods;

import java.util.List;
import kitadder.ItemSerializer;
import kitadder.KitAdder;
import kitadder.KitConfig;
import kitadder.KitStorage;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class MethodAddTo extends KitAdder {
   public static KitAdder getInstance() {
      return main;
   }

   public static void addtoKit(Player p, String kitName) {
      KitConfig.KitFile kf = KitConfig.getKitFile(kitName);
      FileConfiguration config = kf.load();
      ItemStack i = p.getInventory().getItemInMainHand().clone();
      String flat = ItemSerializer.serialize(i);

      List<String> items = config.getStringList("kits." + kitName + ".items");
      items.add(flat);
      config.set("kits." + kitName + ".items", items);

      KitConfig.save(kf.file, config);
      KitStorage.addItem(kitName, i);
      KitConfig.reloadEssentials();
   }
}
