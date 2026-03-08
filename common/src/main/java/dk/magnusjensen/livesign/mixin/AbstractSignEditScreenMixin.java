package dk.magnusjensen.livesign.mixin;

import dk.magnusjensen.livesign.network.ServerboundSignUpdateTextPacket;
import dk.magnusjensen.livesign.platform.Services;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(AbstractSignEditScreen.class)
public abstract class AbstractSignEditScreenMixin {

    @Shadow
    @Final
    private SignBlockEntity sign;

    @Shadow
    @Final
    private boolean isFrontText;

    @Shadow
    @Final
    private String[] messages;

    @Inject(method = "keyPressed", at = @At(value = "RETURN"))
    private void keyPressed(KeyEvent p_446082_, CallbackInfoReturnable<Boolean> cir) {
        Thread.ofVirtual().start(() -> {
            try {
                Thread.sleep(15);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            Services.NETWORK.sendToServer(new ServerboundSignUpdateTextPacket(
                this.sign.getBlockPos(),
                this.isFrontText,
                new String[]{this.messages[0], this.messages[1], this.messages[2], this.messages[3]}
            ));
        });
    }
}
