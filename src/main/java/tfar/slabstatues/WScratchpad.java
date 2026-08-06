package tfar.slabstatues;

import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WScratchpad {
    static void main() throws IOException {
        File file = FabricLoader.getInstance().getGameDir().resolve("heads.txt").toFile();
        File newFile = FabricLoader.getInstance().getGameDir().resolve("new_heads.txt").toFile();
        List<String> newLines = new ArrayList<>();
        Files.deleteIfExists(newFile.toPath());
        try (FileReader fileReader = new FileReader(file)) {
            Set<String> maps = new HashSet<>();
            for (String string : fileReader.readAllLines()) {
                String[] split = string.split(";");
                String split0 = split[0];
                String split1 =  split[1];
                String substring = split1.substring("// statue:spawn/zombie_villager/".length());
                String[] substringSplit = substring.split("/");
                String biome = substringSplit[0];
                String profession = substringSplit[1];

                String mapName = biome +"Map";

                if (!maps.contains(biome)) {
                    maps.add(biome);
                    newLines.add("Map<ResourceKey<VillagerProfession>,Property> "+mapName +" = new HashMap<>();");
                }

                String propertySubstring = split0.substring(46);

                newLines.add(mapName+".put(VillagerProfession."+profession.toUpperCase()+","+propertySubstring+");");


                //       Map<ResourceKey<VillagerProfession>,Property> map0 = new HashMap<>();
                //        map0.put(VillagerProfession.ARMORER,property
                //        VILLAGER_MAP.put(Biomes.PLAINS,map0);
            }
            for (String s : maps) {
                newLines.add("ZOMBIE_VILLAGER_MAP.put(VillagerType."+s.toUpperCase()+","+s+"Map);");
            }

        }catch(Exception e) {
            e.printStackTrace();
        }

        try (FileWriter fileWriter = new FileWriter(newFile)) {
            for (String s : newLines) {
                fileWriter.write(s);
                fileWriter.write("\n");
            }
        }
    }
}
