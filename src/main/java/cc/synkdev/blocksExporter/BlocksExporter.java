package cc.synkdev.blocksExporter;

import co.aikar.commands.BukkitCommandManager;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class BlocksExporter extends JavaPlugin {

    @Getter private static BlocksExporter instance;

    @Override
    public void onEnable() {
        instance = this;
        BukkitCommandManager bcm = new BukkitCommandManager(this);
        bcm.registerCommand(new ExportCmd());

        if (!getDataFolder().exists()) getDataFolder().mkdirs();

    }

    public void log(String s) {
        Bukkit.getConsoleSender().sendMessage(s);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
