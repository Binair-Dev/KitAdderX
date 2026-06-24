package kitadder.commands;

import kitadder.KitConfig;
import kitadder.methods.MethodAddTo;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandAddTo implements CommandExecutor {
   public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
      if (label.equalsIgnoreCase("addtokit") && sender.hasPermission("ka.addto")) {
         if (args.length < 1) {
            sender.sendMessage(ChatColor.RED + "Please insert a kitname to add to!");
            return false;
         } else if (args.length > 1) {
            sender.sendMessage(ChatColor.RED + "Please only insert a kitname!");
            return false;
         } else {
            Player p = (Player)sender;
            String kitName = args[0];
            if (!KitConfig.kitExists(kitName)) {
               p.sendMessage(kitName + ChatColor.RED + " doesn't exist!");
               return false;
            }
            if (p.getInventory().getItemInMainHand().getType().equals(Material.AIR)) {
               p.sendMessage(ChatColor.RED + "You can't add Air to a kit!");
               return true;
            }
            MethodAddTo.addtoKit(p, kitName);
            p.sendMessage(ChatColor.GREEN + kitName + " has been updated!");
            return true;
         }
      }
      return false;
   }
}
