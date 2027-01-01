package dev.rengin.nopause.mixin;

import dev.rengin.nopause.NoPauseConfig;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin {
    @Inject(method = "init", at = @At("TAIL"))
    private void nopause$addToggleButton(CallbackInfo ci) {
        GameMenuScreen screen = (GameMenuScreen) (Object) this;
        ButtonWidget button = ButtonWidget.builder(label(), widget -> {
            NoPauseConfig.toggle();
            widget.setMessage(label());
        }).dimensions(8, screen.height - 28, 120, 20).build();
        ((ScreenAccessor) (Object) screen).nopause$addDrawableChild(button);
    }

    private static Text label() {
        return Text.literal("NoPause: " + (NoPauseConfig.isEnabled() ? "ON" : "OFF"));
    }
}
