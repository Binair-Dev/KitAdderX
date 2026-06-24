package kitadder;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;

public class KitStorage {
    private static final File DATA_FILE = new File("plugins" + File.separator + "KitAdder" + File.separator + "items.yml");

    public static void saveItems(String kitName, List<ItemStack> items) {
        File folder = DATA_FILE.getParentFile();
        if (!folder.exists()) folder.mkdirs();

        YamlConfiguration data = YamlConfiguration.loadConfiguration(DATA_FILE);
        List<Map<String, Object>> serialized = new ArrayList<>();
        for (ItemStack item : items) {
            serialized.add(item.serialize());
        }
        data.set("kits." + kitName, serialized);
        try {
            data.save(DATA_FILE);
        } catch (Exception e) {
            Bukkit.getLogger().severe("[KitAdder] Failed to save kit items: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static boolean hasItems(String kitName) {
        return DATA_FILE.exists() && YamlConfiguration.loadConfiguration(DATA_FILE).contains("kits." + kitName);
    }

    public static List<ItemStack> loadItems(String kitName) {
        YamlConfiguration data = YamlConfiguration.loadConfiguration(DATA_FILE);
        List<Map<?, ?>> raw = data.getMapList("kits." + kitName);
        List<ItemStack> items = new ArrayList<>();
        for (Map<?, ?> map : raw) {
            try {
                ItemStack item = ItemStack.deserialize((Map<String, Object>) map);
                items.add(item);
            } catch (Exception e) {
                Bukkit.getLogger().warning("[KitAdder] Failed to deserialize item: " + e.getMessage());
            }
        }
        return items;
    }

    public static void addItem(String kitName, ItemStack item) {
        List<ItemStack> items = loadItems(kitName);
        items.add(item);
        saveItems(kitName, items);
    }

    public static void deleteItems(String kitName) {
        YamlConfiguration data = YamlConfiguration.loadConfiguration(DATA_FILE);
        data.set("kits." + kitName, null);
        try {
            data.save(DATA_FILE);
        } catch (Exception e) {
            Bukkit.getLogger().severe("[KitAdder] Failed to delete kit items: " + e.getMessage());
        }
    }

    public static void renameItems(String oldName, String newName) {
        List<ItemStack> items = loadItems(oldName);
        if (items != null && !items.isEmpty()) {
            saveItems(newName, items);
            deleteItems(oldName);
        }
    }
}
