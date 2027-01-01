package dev.rengin.nopause.mixin;
import dev.rengin.nopause.NoPauseConfig;
import net.minecraft.client.gui.Element; import net.minecraft.client.gui.Drawable; import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.GameMenuScreen; import net.minecraft.client.gui.widget.ButtonWidget; import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.Shadow; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(GameMenuScreen.class) public abstract class GameMenuScreenMixin {
 @Shadow public int height;
 @Shadow protected abstract <T extends Element & Drawable & Selectable> T addDrawableChild(T element);
 @Inject(method="init",at=@At("TAIL")) private void nopause$addToggleButton(CallbackInfo ci){this.addDrawableChild(ButtonWidget.builder(label(),button->{NoPauseConfig.toggle();button.setMessage(label());}).dimensions(8,this.height-28,120,20).build());}
 private static Text label(){return Text.literal("NoPause: "+(NoPauseConfig.isEnabled()?"ON":"OFF"));}
}
