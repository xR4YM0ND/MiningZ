package net.miningz.util;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.miningz.MiningMain;

public class MiningHelper {

    public static boolean hasRequirement(BlockState blockState) {
        return hasRequirement(blockState.getBlock());
    }

    public static boolean hasRequirement(Block block) {
        return getBlockLevel(block) >= 0;
    }

    public static boolean hasRequiredItemLevel(ItemStack item, BlockState blockState) {
        return hasRequiredItemLevel(item.getItem(), blockState.getBlock());
    }

    public static boolean hasRequiredItemLevel(Item item, Block block) {
        int blockLevel = getBlockLevel(block);
        if (blockLevel >= 0) {
            return getItemLevel(item) >= blockLevel;
        }
        return true;
    }

    public static int getBlockLevel(BlockState blockState) {
        return getBlockLevel(blockState.getBlock());
    }

    public static int getBlockLevel(Block block) {
        return MiningMain.BLOCK_LEVEL_MAP.getOrDefault(Registries.BLOCK.getRawId(block), -1);
    }

    public static int getItemLevel(ItemStack itemStack) {
        return getItemLevel(itemStack.getItem());
    }

    public static int getItemLevel(Item item) {
        return MiningMain.ITEM_LEVEL_MAP.getOrDefault(Registries.ITEM.getRawId(item), -1);
    }
}
