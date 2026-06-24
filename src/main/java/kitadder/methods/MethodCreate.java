package kitadder.methods;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kitadder.ItemSerializer;
import kitadder.KitAdder;
import kitadder.KitConfig;
import kitadder.KitStorage;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class MethodCreate extends KitAdder {
   public static void createKit(Player p, String kitName, int delay) {
      File kitsFile = KitConfig.getKitFile(kitName).file;
      FileConfiguration config = YamlConfiguration.loadConfiguration(kitsFile);
      config.createSection("kits." + kitName);
      List<String> flatItems = new ArrayList<>();
      List<ItemStack> fullItems = new ArrayList<>();

      for (ItemStack i : p.getInventory().getContents()) {
         if (i != null && i.getType() != Material.AIR) {
            flatItems.add(ItemSerializer.serialize(i));
            fullItems.add(i.clone());
         }
      }

      config.set("kits." + kitName + ".delay", delay);
      config.set("kits." + kitName + ".items", flatItems);

      KitConfig.save(kitsFile, config);
      KitStorage.saveItems(kitName, fullItems);
      KitConfig.reloadEssentials();
   }
}
