package dev.rengin.nopause.mixin;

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
    private void nopause$keepRunningWhenUnfocused(CallbackInfoReturnable<Boolean> cir) {
        // Keep the game ticking when focus is lost, but leave the actual pause
        // screen (opened with Esc) fully functional.
        if (this.currentScreen == null) {
            cir.setReturnValue(false);
        }
    }
}
