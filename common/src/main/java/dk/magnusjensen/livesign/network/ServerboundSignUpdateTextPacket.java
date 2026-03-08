package dk.magnusjensen.livesign.network;

import dk.magnusjensen.livesign.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ServerboundSignUpdateTextPacket(
    BlockPos pos,
    boolean isFrontText,
    String[] lines
) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<ServerboundSignUpdateTextPacket> TYPE = new CustomPacketPayload.Type<>(Utils.modLoc("sign_update_text"));

    public static final StreamCodec<FriendlyByteBuf, ServerboundSignUpdateTextPacket> STREAM_CODEC = CustomPacketPayload.codec(
        ServerboundSignUpdateTextPacket::write, ServerboundSignUpdateTextPacket::new
    );

    private ServerboundSignUpdateTextPacket(FriendlyByteBuf buffer) {
        this(buffer.readBlockPos(), buffer.readBoolean(), new String[4]);

        for (int i = 0; i < 4; i++) {
            this.lines[i] = buffer.readUtf(384);
        }
    }


    private void write(FriendlyByteBuf buffer) {
        buffer.writeBlockPos(this.pos);
        buffer.writeBoolean(this.isFrontText);

        for (int i = 0; i < 4; i++) {
            buffer.writeUtf(this.lines[i]);
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
