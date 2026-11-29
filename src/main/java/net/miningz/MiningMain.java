package net.miningz;

import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import net.miningz.init.*;
import net.miningz.network.MiningServerPacket;

import java.util.Map;

public class MiningMain implements ModInitializer {

    public static volatile Map<Integer, Integer> BLOCK_LEVEL_MAP = Map.of();
    public static volatile Map<Integer, Integer> ITEM_LEVEL_MAP = Map.of();
    public static volatile float UNDERLEVELED_MINING_SPEED = 1.0F;

    @Override
    public void onInitialize() {
        ConfigInit.init();
        RuleInit.init();
        ItemInit.init();
        TagInit.init();
        LoaderInit.init();
        EventInit.init();
        MiningServerPacket.init();
    }

    public static void setMiningData(Map<Integer, Integer> itemLevelMap, Map<Integer, Integer> blockLevelMap, float underleveledMiningSpeed) {
        ITEM_LEVEL_MAP = itemLevelMap;
        BLOCK_LEVEL_MAP = blockLevelMap;
        UNDERLEVELED_MINING_SPEED = underleveledMiningSpeed;
    }

    public static Identifier identifierOf(String name) {
        return Identifier.of("miningz", name);
    }
}
