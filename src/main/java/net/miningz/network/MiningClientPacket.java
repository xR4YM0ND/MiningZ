package net.miningz.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.miningz.MiningMain;
import net.miningz.access.ClientPlayerEntityAccess;
import net.miningz.network.packet.HarvestSyncPacket;
import net.miningz.network.packet.ProspectorPacket;

import java.util.ArrayList;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class MiningClientPacket {

    public static void init() {
        ClientPlayNetworking.registerGlobalReceiver(HarvestSyncPacket.PACKET_ID, (payload, context) -> {
            context.client().execute(() -> {
                MiningMain.setMiningData(payload.itemLevelMap(), payload.blockLevelMap(), payload.underleveledMiningSpeed());
            });
        });
        ClientPlayNetworking.registerGlobalReceiver(ProspectorPacket.PACKET_ID, (payload, context) -> {
            context.client().execute(() -> {
                ClientPlayerEntity clientPlayerEntity = context.player();
                ((ClientPlayerEntityAccess) clientPlayerEntity).miningZ$setProspectorBlocks(new ArrayList<>(payload.blockIds()));
                BlockSoundGroup blockSoundGroup = clientPlayerEntity.getWorld().getBlockState(payload.pos()).getSoundGroup();

                clientPlayerEntity.getWorld().playSound(clientPlayerEntity, payload.pos(), blockSoundGroup.getHitSound(), SoundCategory.BLOCKS, (blockSoundGroup.getVolume() + 1.0F) / 6.0F,
                        blockSoundGroup.getPitch() * 0.5F);
            });
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            MiningMain.setMiningData(Map.of(), Map.of(), 1.0F);
        });
    }
}
