package kitadder.commands;

import kitadder.KitConfig;
import kitadder.methods.MethodCreate;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandCreate implements CommandExecutor {
   public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
      if (label.equalsIgnoreCase("createkit") && sender.hasPermission("ka.create")) {
         if (args.length > 2) {
            sender.sendMessage(ChatColor.RED + "Please only insert the kit name and delay as an argument!!");
            return false;
         }
         if (args.length == 0) {
            sender.sendMessage(ChatColor.RED + "Please insert a valid kit name (and delay)!!");
            return false;
         }

         int delay;
         if (args.length == 1) {
            delay = 6000;
         } else {
            try {
               delay = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
               sender.sendMessage(ChatColor.RED + "Invalid delay number!");
               return false;
            }
         }

         Player p = (Player)sender;
         String kitName = args[0];
         if (KitConfig.kitExists(kitName)) {
            p.sendMessage(ChatColor.RED + kitName + " already exists!");
            return false;
         }

         MethodCreate.createKit(p, kitName, delay);
         p.sendMessage(ChatColor.GREEN + kitName + " has been created!");
         return true;
      }
      return false;
   }
}
