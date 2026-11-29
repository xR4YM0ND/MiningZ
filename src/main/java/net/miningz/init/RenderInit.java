package net.miningz.init;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.miningz.access.ClientPlayerEntityAccess;
import net.miningz.util.MiningHelper;

import java.util.List;

@Environment(EnvType.CLIENT)
public class RenderInit {

    public static void init() {
        HudRenderCallback.EVENT.register((context, tickDelta) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && !client.options.hudHidden && !((ClientPlayerEntityAccess) client.player).miningZ$getProspectorBlocks().isEmpty()) {
                List<Identifier> blockIds = ((ClientPlayerEntityAccess) client.player).miningZ$getProspectorBlocks();
                for (int i = 0; i < blockIds.size(); i++) {
                    Block block = Registries.BLOCK.get(blockIds.get(i));
                    Text name = block.getName();
                    int x = context.getScaledWindowWidth() - 24 + ConfigInit.CONFIG.prospectorX;
                    int y = context.getScaledWindowHeight() - 16 - 18 * i - 8 + ConfigInit.CONFIG.prospectorY;
                    context.drawItem(block.asItem().getDefaultStack(), x, y);
                    context.drawText(client.textRenderer, name, x - 4 - client.textRenderer.getWidth(name), y + 3, 0xFFFFFF, false);
                }
            }
        });

        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            int itemLevel = MiningHelper.getItemLevel(stack);
            if (itemLevel >= 0) {
                lines.add(Text.translatable("item.miningz.harvest_level", itemLevel).formatted(Formatting.DARK_GREEN));
            }
            if (stack.getItem() instanceof BlockItem blockItem) {
                int blockLevel = MiningHelper.getBlockLevel(blockItem.getBlock());
                if (blockLevel >= 0) {
                    lines.add(Text.translatable("item.miningz.harvest_level", blockLevel).formatted(Formatting.GRAY));
                }
            }
        });
    }

}
