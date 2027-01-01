package dev.rengin.nopause.mixin;

import dev.rengin.nopause.NoPauseConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow @Final public GameOptions options;

    @Inject(method = "tick", at = @At("HEAD"))
    private void nopause$applyFocusPauseSetting(CallbackInfo ci) {
        NoPauseConfig.apply(this.options);
    }
}
