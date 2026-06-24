package kitadder;

import java.lang.reflect.Method;
import java.util.Base64;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;

public class NbtItemSerializer {

    private static boolean initialized = false;
    private static Method asNMSCopyMethod;
    private static Method asBukkitCopyMethod;
    private static Method nmsItemStackFromTag;
    private static Method nmsItemStackSave;
    private static Method nbtToBytes;
    private static Method nbtFromBytes;
    private static Class<?> compoundTagClass;

    static {
        try {
            String version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
            String obcPackage = "org.bukkit.craftbukkit." + version;

            Class<?> craftItemStackClass = Class.forName(obcPackage + ".inventory.CraftItemStack");
            asNMSCopyMethod = craftItemStackClass.getDeclaredMethod("asNMSCopy", ItemStack.class);
            asBukkitCopyMethod = craftItemStackClass.getDeclaredMethod("asBukkitCopy",
                    Class.forName("net.minecraft.world.item.ItemStack"));

            Class<?> nmsItemStackClass = Class.forName("net.minecraft.world.item.ItemStack");

            String[] nbtClassNames = {
                "net.minecraft.nbt.CompoundTag",
                "net.minecraft.nbt.NBTTagCompound"
            };
            for (String name : nbtClassNames) {
                try {
                    compoundTagClass = Class.forName(name);
                    break;
                } catch (Exception ignored) {}
            }
            if (compoundTagClass == null) {
                throw new ClassNotFoundException("Cannot find CompoundTag/NBTTagCompound");
            }

            String[] fromTagNames = {"of", "a"};
            for (String name : fromTagNames) {
                try {
                    nmsItemStackFromTag = nmsItemStackClass.getMethod(name, compoundTagClass);
                    break;
                } catch (Exception ignored) {}
            }
            if (nmsItemStackFromTag == null) {
                throw new NoSuchMethodException("Cannot find ItemStack of/a(NBTTagCompound)");
            }

            String[] saveMethodNames = {"save", "b"};
            for (String name : saveMethodNames) {
                try {
                    nmsItemStackSave = nmsItemStackClass.getMethod(name, compoundTagClass);
                    break;
                } catch (Exception ignored) {}
            }
            if (nmsItemStackSave == null) {
                throw new NoSuchMethodException("Cannot find ItemStack save/b method");
            }

            String[][] nbtIoAttempts = {
                {"net.minecraft.nbt.NbtIo", "toByteArray", "fromByteArray"},
                {"net.minecraft.nbt.NBTCompressedStreamTools", "a", "a"}
            };
            for (String[] attempt : nbtIoAttempts) {
                try {
                    Class<?> nbtIoClass = Class.forName(attempt[0]);
                    nbtToBytes = nbtIoClass.getMethod(attempt[1], compoundTagClass);
                    nbtFromBytes = nbtIoClass.getMethod(attempt[2], byte[].class);
                    break;
                } catch (Exception ignored) {}
            }
            if (nbtToBytes == null) {
                throw new NoSuchMethodException("Cannot find NbtIo method");
            }

            initialized = true;
        } catch (Exception e) {
            Bukkit.getLogger().severe("[KitAdder] NBT init error: " + e.getMessage());
        }
    }

    public static String serialize(ItemStack item) {
        if (!initialized) return null;
        try {
            Object nmsItem = asNMSCopyMethod.invoke(null, item);
            if (nmsItem == null) return null;

            Object tag = compoundTagClass.getDeclaredConstructor().newInstance();
            nmsItemStackSave.invoke(nmsItem, tag);

            byte[] bytes = (byte[]) nbtToBytes.invoke(null, tag);
            return Base64.getEncoder().encodeToString(bytes);
        } catch (Exception e) {
            Bukkit.getLogger().severe("[KitAdder] NBT serialize error: " + e.getMessage());
            return null;
        }
    }

    public static ItemStack deserialize(String base64) {
        if (!initialized) return null;
        try {
            byte[] bytes = Base64.getDecoder().decode(base64);
            Object tag = nbtFromBytes.invoke(null, bytes);

            Object nmsItem = nmsItemStackFromTag.invoke(null, tag);
            return (ItemStack) asBukkitCopyMethod.invoke(null, nmsItem);
        } catch (Exception e) {
            Bukkit.getLogger().severe("[KitAdder] NBT deserialize error: " + e.getMessage());
            return null;
        }
    }
}
