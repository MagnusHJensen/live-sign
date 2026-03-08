package dk.magnusjensen.livesign;

import dk.magnusjensen.livesign.network.ServerboundSignUpdateTextPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;

import java.util.List;
import java.util.stream.Stream;


public class CommonClass {
    public static void init() {

    }

    public static void handleSignTextUpdate(ServerPlayer player, ServerboundSignUpdateTextPacket payload) {
        player.resetLastActionTime();
        ServerLevel serverlevel = player.serverLevel();
        BlockPos blockpos = payload.pos();
        if (serverlevel.hasChunkAt(blockpos)) {
            BlockEntity var6 = serverlevel.getBlockEntity(blockpos);
            if (!(var6 instanceof SignBlockEntity sbe)) {
                return;
            }

            List<String> list = Stream.of(payload.lines()).map(ChatFormatting::stripFormatting).toList();
            player.getTextFilter().processMessageBundle(list).thenAcceptAsync(filteredTexts -> {
                if (!sbe.isWaxed() && player.getUUID().equals(sbe.getPlayerWhoMayEdit())) {
                    sbe.updateText((p_277776_) -> sbe.setMessages(player, filteredTexts, p_277776_), payload.isFrontText());
                    serverlevel.sendBlockUpdated(sbe.getBlockPos(), sbe.getBlockState(), sbe.getBlockState(), 3);
                }
            });
        }
    }
}