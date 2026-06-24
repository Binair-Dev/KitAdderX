package kitadder.commands;

import kitadder.KitConfig;
import kitadder.methods.MethodDelete;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandDelete implements CommandExecutor {
   public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
      if (label.equalsIgnoreCase("deletekit") && sender.hasPermission("ka.delete")) {
         if (args.length > 1) {
            sender.sendMessage(ChatColor.RED + "Please only insert the kitname to delete!");
            return false;
         } else if (args.length < 1) {
            sender.sendMessage(ChatColor.RED + "Please insert the kitname to delete!");
            return false;
         } else {
            Player p = (Player)sender;
            String kitName = args[0];
            if (!KitConfig.kitExists(kitName)) {
               p.sendMessage(kitName + ChatColor.RED + " doesn't exist!");
               p.sendMessage(ChatColor.RED + "Remember, kits are case sensitive!");
               return false;
            }
            MethodDelete.deleteKit(kitName);
            p.sendMessage(ChatColor.GREEN + kitName + " has been deleted!");
            return true;
         }
      }
      return false;
   }
}
