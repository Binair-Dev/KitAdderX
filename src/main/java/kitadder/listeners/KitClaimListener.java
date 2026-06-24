package kitadder.listeners;

import java.io.File;
import java.util.List;
import java.util.UUID;
import kitadder.EssentialsMessages;
import kitadder.KitConfig;
import kitadder.KitStorage;
import kitadder.Lang;
import net.ess3.api.IUser;
import net.ess3.api.events.KitClaimEvent;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

public class KitClaimListener implements Listener {

    private static final File USERDATA = new File("plugins" + File.separator + "Essentials" + File.separator + "userdata");

    @EventHandler(priority = EventPriority.HIGH)
    public void onKitClaim(KitClaimEvent event) {
        String kitName = event.getKit().getName();
        if (!KitStorage.hasItems(kitName)) return;

        event.setCancelled(true);
        IUser iuser = event.getUser();
        Player p = iuser.getBase();
        UUID uuid = iuser.getBase().getUniqueId();

        long delay = KitConfig.getDelay(kitName);
        if (delay > 0) {
            long lastUsed = getLastUsed(uuid, kitName);
            long elapsed = (System.currentTimeMillis() - lastUsed) / 1000;
            if (elapsed < delay) {
                long remaining = delay - elapsed;
                p.sendMessage(EssentialsMessages.formatCooldown(remaining));
                return;
            }
        }

        List<ItemStack> items = KitStorage.loadItems(kitName);
        if (items == null || items.isEmpty()) {
            p.sendMessage(String.format(Lang.get("no-items"), kitName));
            return;
        }

        boolean gaveAny = false;
        for (ItemStack item : items) {
            if (item == null) continue;
            p.getInventory().addItem(item.clone()).values().forEach(drop ->
                p.getWorld().dropItemNaturally(p.getLocation(), drop));
            gaveAny = true;
        }

        if (gaveAny) {
            setLastUsed(uuid, kitName);
            p.sendMessage(String.format(Lang.get("received"), kitName));
        }
    }

    private long getLastUsed(UUID uuid, String kitName) {
        File file = new File(USERDATA, uuid.toString() + ".yml");
        if (!file.exists()) return 0;
        YamlConfiguration data = YamlConfiguration.loadConfiguration(file);
        return data.getLong("kits." + kitName, 0);
    }

    private void setLastUsed(UUID uuid, String kitName) {
        File file = new File(USERDATA, uuid.toString() + ".yml");
        YamlConfiguration data = YamlConfiguration.loadConfiguration(file);
        data.set("kits." + kitName, System.currentTimeMillis());
        try {
            data.save(file);
        } catch (Exception e) {
            org.bukkit.Bukkit.getLogger().severe("[KitAdder] Failed to save cooldown: " + e.getMessage());
        }
    }


}
