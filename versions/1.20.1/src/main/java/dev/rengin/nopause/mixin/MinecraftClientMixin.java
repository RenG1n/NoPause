package dev.rengin.nopause.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow public net.minecraft.client.gui.screen.Screen currentScreen;

    @Inject(method = "isPaused", at = @At("HEAD"), cancellable = true)
    private void nopause$keepRunningWhenUnfocused(CallbackInfoReturnable<Boolean> cir) {
        // The pause screen remains untouched: only suppress the implicit pause
        // state while no screen is open (the usual window-focus-loss case).
        if (this.currentScreen == null) {
            cir.setReturnValue(false);
        }
    }
}
