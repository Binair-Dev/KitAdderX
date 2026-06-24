package kitadder;

import Metrics.Metrics;
import java.io.File;
import java.io.IOException;
import kitadder.commands.CommandAddTo;
import kitadder.commands.CommandCreate;
import kitadder.commands.CommandDelete;
import kitadder.commands.CommandIDAdd;
import kitadder.commands.CommandRename;
import kitadder.listeners.KitClaimListener;
import org.bukkit.plugin.java.JavaPlugin;

public class KitAdder extends JavaPlugin {
   public KitAdder Plugin;
   public static KitAdder main;

   public void onEnable() {
      this.Plugin = this;
      main = this;
      Lang.init(this.getDataFolder());
      EssentialsMessages.init(new File("plugins" + File.separator + "Essentials"));
      this.getLogger().info("KitAdder plugin has been enabled!");
      this.getCommand("createkit").setExecutor(new CommandCreate());
      this.getCommand("deletekit").setExecutor(new CommandDelete());
      this.getCommand("addtokit").setExecutor(new CommandAddTo());
      this.getCommand("idadd").setExecutor(new CommandIDAdd());
      this.getCommand("renamekit").setExecutor(new CommandRename());
      this.getServer().getPluginManager().registerEvents(new KitClaimListener(), this);

      try {
         Metrics metrics = new Metrics(this);
         metrics.start();
      } catch (IOException var2) {
      }
   }

   public void onDisable() {
      this.getLogger().info("KitAdder plugin has been disabled!");
      this.Plugin = null;
   }

   public static KitAdder getInstance() {
      return main;
   }

   public String whatColor(String colorInHex) {
      switch (colorInHex.hashCode()) {
         case 1468076118:
            if (colorInHex.equals("1E1B1B")) {
               return "black";
            }
            break;
         case 1481972410:
            if (colorInHex.equals("253192")) {
               return "blue";
            }
            break;
         case 1484866947:
            if (colorInHex.equals("287697")) {
               return "cyan";
            }
            break;
         case 1522666683:
            if (colorInHex.equals("3B511A")) {
               return "green";
            }
            break;
         case 1536031359:
            if (colorInHex.equals("41CD34")) {
               return "lime";
            }
            break;
         case 1537415229:
            if (colorInHex.equals("434343")) {
               return "gray";
            }
            break;
         case 1564164585:
            if (colorInHex.equals("51301A")) {
               return "brown";
            }
            break;
         case 1597569520:
            if (colorInHex.equals("6689D3")) {
               return "light_blue";
            }
            break;
         case 1637114626:
            if (colorInHex.equals("7B2FBE")) {
               return "purple";
            }
            break;
         case 1923849123:
            if (colorInHex.equals("ABABAB")) {
               return "silver";
            }
            break;
         case 1938191584:
            if (colorInHex.equals("B3312C")) {
               return "red";
            }
            break;
         case 1966883728:
            if (colorInHex.equals("C354CD")) {
               return "magenta";
            }
            break;
         case 2000216652:
            if (colorInHex.equals("D88198")) {
               return "pink";
            }
            break;
         case 2012570099:
            if (colorInHex.equals("DECF2A")) {
               return "yellow";
            }
            break;
         case 2038087581:
            if (colorInHex.equals("EB8844")) {
               return "orange";
            }
            break;
         case 2050503294:
            if (colorInHex.equals("F0F0F0")) {
               return "white";
            }
      }
      return "COULDN'T FIND COLOR: " + colorInHex;
   }

   public KitAdder getPlugin() {
      return this.Plugin;
   }
}
