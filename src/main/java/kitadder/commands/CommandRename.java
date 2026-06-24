package kitadder.commands;

import kitadder.KitConfig;
import kitadder.methods.MethodRename;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandRename implements CommandExecutor {
   public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
      if (label.equalsIgnoreCase("renamekit") && sender.hasPermission("ka.rename")) {
         if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Please insert a kitname to rename, and the new name to rename it too.");
            return false;
         } else if (args.length > 3) {
            sender.sendMessage(ChatColor.RED + "Please only insert the required arguments : kitname, new kitname!");
            return false;
         } else {
            Player p = (Player)sender;
            String OldKit = args[0];
            String NewKit = args[1];
            if (!KitConfig.kitExists(OldKit)) {
               p.sendMessage(OldKit + ChatColor.RED + " doesn't exist!");
               return false;
            }
            MethodRename.renameKit(OldKit, NewKit);
            p.sendMessage(ChatColor.GREEN + OldKit + " has been renamed to " + NewKit + ".");
            return true;
         }
      }
      return false;
   }
}
