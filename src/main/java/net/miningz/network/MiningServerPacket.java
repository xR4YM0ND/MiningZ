package net.miningz.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.miningz.MiningMain;
import net.miningz.network.packet.HarvestSyncPacket;
import net.miningz.network.packet.ProspectorPacket;

import java.util.List;

public class MiningServerPacket {

    public static void init() {
        PayloadTypeRegistry.playS2C().register(HarvestSyncPacket.PACKET_ID, HarvestSyncPacket.PACKET_CODEC);
        PayloadTypeRegistry.playS2C().register(ProspectorPacket.PACKET_ID, ProspectorPacket.PACKET_CODEC);
    }

    public static void writeS2CHarvestSyncPacket(ServerPlayerEntity serverPlayerEntity) {
        ServerPlayNetworking.send(serverPlayerEntity, new HarvestSyncPacket(MiningMain.ITEM_LEVEL_MAP, MiningMain.BLOCK_LEVEL_MAP, MiningMain.UNDERLEVELED_MINING_SPEED));
    }

    public static void writeS2CProspectorPacket(ServerPlayerEntity serverPlayerEntity, BlockPos pos, List<Identifier> blockIds) {
        ServerPlayNetworking.send(serverPlayerEntity, new ProspectorPacket(pos, blockIds));
    }
}
