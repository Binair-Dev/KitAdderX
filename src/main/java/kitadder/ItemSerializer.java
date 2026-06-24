package kitadder;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;

public class ItemSerializer {

    public static String serialize(ItemStack i) {
        StringBuilder sb = new StringBuilder();
        StringBuilder metaText = new StringBuilder();

        ItemMeta meta = i.getItemMeta();

        if (meta instanceof SkullMeta) {
            SkullMeta skull = (SkullMeta) meta;
            if (skull.hasOwner()) {
                metaText.append(" player:").append(skull.getOwner());
            }
        }

        if (meta instanceof BookMeta) {
            BookMeta bm = (BookMeta) meta;
            StringBuilder ttr = new StringBuilder();
            if (bm.hasTitle()) {
                ttr.append(" title:").append(bm.getTitle());
            }
            if (bm.hasAuthor()) {
                ttr.append(" author:").append(bm.getAuthor());
            }
            if (bm.hasLore()) {
                ttr.append(" lore:");
                for (String line : bm.getLore()) {
                    ttr.append(line.replace(" ", "_")).append("|");
                }
                if (ttr.charAt(ttr.length() - 1) == '|') {
                    ttr.setLength(ttr.length() - 1);
                }
            }
            if (bm.hasPages()) {
                String bookFileName = "plugins/Essentials/books/" + System.currentTimeMillis() + ".txt";
                try {
                    File bookFile = new File(bookFileName);
                    bookFile.getParentFile().mkdirs();
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFile))) {
                        for (String page : bm.getPages()) {
                            bw.write(page);
                            bw.newLine();
                        }
                    }
                    ttr.append(" book:").append(bookFileName);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            metaText.append(ttr);
        }

        if (!i.getEnchantments().isEmpty()) {
            for (Enchantment e : i.getEnchantments().keySet()) {
                metaText.append(" ").append(e.getKey().getKey()).append(":").append(i.getEnchantments().get(e));
            }
        }

        if (meta instanceof LeatherArmorMeta) {
            LeatherArmorMeta lam = (LeatherArmorMeta) meta;
            metaText.append(" color:")
                    .append(lam.getColor().getRed()).append(",")
                    .append(lam.getColor().getGreen()).append(",")
                    .append(lam.getColor().getBlue());
        }

        if (meta.hasDisplayName()) {
            String name = meta.getDisplayName().replace(" ", "_");
            metaText.append(" name:").append(name);
        }

        if (meta.hasLore()) {
            metaText.append(" lore:");
            for (String s : meta.getLore()) {
                metaText.append(s.replace(" ", "_")).append("|");
            }
            if (metaText.charAt(metaText.length() - 1) == '|') {
                metaText.setLength(metaText.length() - 1);
            }
        }

        if (meta instanceof PotionMeta) {
            PotionMeta pm = (PotionMeta) meta;
            PotionData pd = pm.getBasePotionData();
            PotionType type = pd.getType();
            if (type != PotionType.WATER && type != PotionType.MUNDANE && type != PotionType.THICK && type != PotionType.AWKWARD) {
                metaText.append(" ").append(type.toString().toLowerCase());
                if (pd.isUpgraded()) metaText.append("_upgraded");
                if (pd.isExtended()) metaText.append("_extended");
            }
        }

        sb.append(i.getType().getKey().toString());
        sb.append(" ").append(i.getAmount());
        sb.append(metaText);

        return sb.toString();
    }
}
