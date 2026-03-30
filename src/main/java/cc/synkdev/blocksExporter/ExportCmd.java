package cc.synkdev.blocksExporter;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Default;
import org.bukkit.Material;
import org.json.JSONArray;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;

@CommandAlias("exportblocks")
public class ExportCmd extends BaseCommand {
    private final BlocksExporter core = BlocksExporter.getInstance();
    @Default
    public void onDefault() {
        long time = System.currentTimeMillis();
        List<Material> list = Arrays.stream(Material.values()).filter(Material::isBlock).toList();
        JSONArray array = new JSONArray();
        for (Material material : list) {
            array.put(material.name().toUpperCase());
        }

        File file = new File(core.getDataFolder(), "export.json");
        try {
            Files.write(file.toPath(), array.toString().getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        core.log("Exported in "+(System.currentTimeMillis()-time)+" ms");
    }
}
