package dev.rengin.nopause.mixin;

import dev.rengin.nopause.NoPauseConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin {
    @Inject(method = "init", at = @At("TAIL"))
    private void nopause$addToggleButton(CallbackInfo ci) {
        GameMenuScreen screen = (GameMenuScreen) (Object) this;
        screen.addDrawableChild(ButtonWidget.builder(net.minecraft.text.Text.literal("NoPause: " + (dev.rengin.nopause.NoPauseConfig.isEnabled() ? "ON" : "OFF")), button -> {
            NoPauseConfig.toggle();
            button.setMessage(net.minecraft.text.Text.literal("NoPause: " + (dev.rengin.nopause.NoPauseConfig.isEnabled() ? "ON" : "OFF")));
        }).dimensions(8, this.height - 28, 120, 20).build());
    }
}
