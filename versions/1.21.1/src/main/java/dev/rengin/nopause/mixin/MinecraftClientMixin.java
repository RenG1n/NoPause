package dev.rengin.nopause.mixin;

import dev.rengin.nopause.NoPauseConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow public Screen currentScreen;

    @Inject(method = "isPaused", at = @At("HEAD"), cancellable = true)
    private void nopause$preventFocusPause(CallbackInfoReturnable<Boolean> cir) {
        if (NoPauseConfig.isEnabled() && this.currentScreen == null) {
            cir.setReturnValue(false);
        }
    }
}
