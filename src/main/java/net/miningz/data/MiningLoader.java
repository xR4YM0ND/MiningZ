package net.miningz.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.miningz.MiningMain;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.Reader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public record MiningLoader(RegistryWrapper.WrapperLookup wrapperLookup) implements SimpleSynchronousResourceReloadListener {

    public static final Identifier ID = MiningMain.identifierOf("miningz");

    public static Map<Integer, Integer> BLOCK_ID_MAP = Map.of();
    public static Map<Integer, Integer> ITEM_ID_MAP = Map.of();
    public static Map<TagKey<Block>, Integer> BLOCK_TAG_MAP = Map.of();
    public static Map<TagKey<Item>, Integer> ITEM_TAG_MAP = Map.of();

    private static final Logger LOGGER = LogManager.getLogger("MiningZ");

    @Override
    public Identifier getFabricId() {
        return ID;
    }

    @Override
    public void reload(ResourceManager manager) {
        Map<Identifier, JsonObject> dataMap = new LinkedHashMap<>();
        manager.findResources("mining", id -> id.getPath().endsWith(".json")).forEach((id, resourceRef) -> {
            try (Reader reader = resourceRef.getReader()) {
                dataMap.put(id, JsonParser.parseReader(reader).getAsJsonObject());
            } catch (Exception e) {
                LOGGER.error("Error occurred while loading resource {}. {}", id.toString(), e.toString());
            }
        });

        Set<Integer> replacedLevels = new HashSet<>();
        for (JsonObject data : dataMap.values()) {
            for (int i = 0; i <= 100; i++) {
                if (data.get(String.valueOf(i)) instanceof JsonObject jsonObject && JsonHelper.getBoolean(jsonObject, "replace", false)) {
                    replacedLevels.add(i);
                }
            }
        }

        Map<Integer, Integer> blockIdMap = new HashMap<>();
        Map<Integer, Integer> itemIdMap = new HashMap<>();
        Map<TagKey<Block>, Integer> blockTagMap = new HashMap<>();
        Map<TagKey<Item>, Integer> itemTagMap = new HashMap<>();

        dataMap.forEach((id, data) -> {
            try {
                for (int i = 0; i <= 100; i++) {
                    if (data.get(String.valueOf(i)) instanceof JsonObject jsonObject) {
                        if (replacedLevels.contains(i) && !JsonHelper.getBoolean(jsonObject, "replace", false)) {
                            continue;
                        }
                        readEntries(id, jsonObject, "items", i, Registries.ITEM, itemIdMap, itemTagMap);
                        readEntries(id, jsonObject, "blocks", i, Registries.BLOCK, blockIdMap, blockTagMap);
                    }
                }
            } catch (Exception e) {
                LOGGER.error("Error occurred while loading resource {}. {}", id.toString(), e.toString());
            }
        });

        BLOCK_ID_MAP = blockIdMap;
        ITEM_ID_MAP = itemIdMap;
        BLOCK_TAG_MAP = blockTagMap;
        ITEM_TAG_MAP = itemTagMap;
    }

    private static <T> void readEntries(Identifier fileId, JsonObject jsonObject, String key, int level, Registry<T> registry, Map<Integer, Integer> idMap, Map<TagKey<T>, Integer> tagMap) {
        for (JsonElement jsonElement : JsonHelper.getArray(jsonObject, key, new JsonArray())) {
            String entryId = jsonElement.getAsString();
            boolean isTag = entryId.startsWith("#");
            Identifier identifier = Identifier.tryParse(isTag ? entryId.substring(1) : entryId);

            if (identifier == null) {
                LOGGER.warn("{} contains an invalid id called {}.", fileId.toString(), entryId);
            } else if (isTag) {
                tagMap.put(TagKey.of(registry.getKey(), identifier), level);
            } else if (registry.containsId(identifier)) {
                idMap.put(registry.getRawId(registry.get(identifier)), level);
            } else {
                LOGGER.warn("{} contains an unrecognized {} id called {}.", fileId.toString(), key, identifier);
            }
        }
    }
}
