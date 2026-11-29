package net.miningz.util;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.miningz.MiningMain;
import net.miningz.data.MiningLoader;
import net.miningz.init.ConfigInit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LoaderHelper {

    private static final Logger LOGGER = LogManager.getLogger("MiningZ");

    public static void updateMiningData() {
        Map<Integer, Integer> itemLevelMap = new HashMap<>();
        Map<Integer, Integer> blockLevelMap = new HashMap<>();

        resolveTags(Registries.ITEM, MiningLoader.ITEM_TAG_MAP, itemLevelMap);
        resolveTags(Registries.BLOCK, MiningLoader.BLOCK_TAG_MAP, blockLevelMap);

        itemLevelMap.putAll(MiningLoader.ITEM_ID_MAP);
        blockLevelMap.putAll(MiningLoader.BLOCK_ID_MAP);

        MiningMain.setMiningData(itemLevelMap, blockLevelMap, Math.max(0.0F, ConfigInit.CONFIG.underleveledMiningSpeed));
    }

    private static <T> void resolveTags(Registry<T> registry, Map<TagKey<T>, Integer> tagMap, Map<Integer, Integer> levelMap) {
        tagMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(entry -> {
            Optional<RegistryEntryList.Named<T>> entryList = registry.getEntryList(entry.getKey());
            if (entryList.isEmpty()) {
                LOGGER.warn("Mining data contains an unrecognized tag id called {}.", entry.getKey().id());
                return;
            }
            for (RegistryEntry<T> registryEntry : entryList.get()) {
                levelMap.put(registry.getRawId(registryEntry.value()), entry.getValue());
            }
        });
    }

}
