package net.miningz.network.packet;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.miningz.MiningMain;

import java.util.List;

public record ProspectorPacket(BlockPos pos, List<Identifier> blockIds) implements CustomPayload {

    public static final CustomPayload.Id<ProspectorPacket> PACKET_ID = new CustomPayload.Id<>(MiningMain.identifierOf("prospector_packet"));

    public static final PacketCodec<RegistryByteBuf, ProspectorPacket> PACKET_CODEC = PacketCodec.of((value, buf) -> {
        buf.writeBlockPos(value.pos);
        buf.writeCollection(value.blockIds, PacketByteBuf::writeIdentifier);
    }, buf -> new ProspectorPacket(buf.readBlockPos(), buf.readList(PacketByteBuf::readIdentifier)));

    @Override
    public Id<? extends CustomPayload> getId() {
        return PACKET_ID;
    }

}
