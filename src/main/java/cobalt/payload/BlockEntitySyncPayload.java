package cobalt.payload;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record BlockEntitySyncPayload(BlockPos pos, int value) implements CustomPacketPayload {
    public static final Type<BlockEntitySyncPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("cobalt", "be_sync"));

    public static final StreamCodec<FriendlyByteBuf, BlockEntitySyncPayload> STREAM_CODEC = StreamCodec.of(
            (buf, payload) -> {
                buf.writeBlockPos(payload.pos());
                buf.writeInt(payload.value());
            },
            buf -> new BlockEntitySyncPayload(buf.readBlockPos(), buf.readInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}