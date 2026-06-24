package kitadder.commands;

import kitadder.KitConfig;
import kitadder.methods.MethodIDAdd;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandIDAdd implements CommandExecutor {
   public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
      if (label.equalsIgnoreCase("idadd") && sender.hasPermission("ka.idadd")) {
         if (args.length < 3) {
            sender.sendMessage(ChatColor.RED + "Please insert a kitname, material name and quantity!");
            return false;
         } else if (args.length > 3) {
            sender.sendMessage(ChatColor.RED + "Please only insert: kitname, material name, quantity!");
            return false;
         } else {
            Player p = (Player)sender;
            String kitName = args[0];
            Material material = Material.matchMaterial(args[1]);
            int quan;
            try {
               quan = Integer.parseInt(args[2]);
            } catch (NumberFormatException e) {
               sender.sendMessage(ChatColor.RED + "Invalid quantity!");
               return false;
            }
            if (material == null) {
               sender.sendMessage(ChatColor.RED + "Invalid material name!");
               return false;
            }
            if (!KitConfig.kitExists(kitName)) {
               p.sendMessage(kitName + ChatColor.RED + " doesn't exist!");
               return false;
            }
            MethodIDAdd.IDAdd(kitName, material, quan);
            p.sendMessage(ChatColor.GREEN + kitName + " has been updated!");
            return true;
         }
      }
      return false;
   }
}
