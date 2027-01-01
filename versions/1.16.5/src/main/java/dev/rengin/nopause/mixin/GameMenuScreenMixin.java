package dev.rengin.nopause.mixin;
import dev.rengin.nopause.NoPauseConfig;
import net.minecraft.client.gui.screen.GameMenuScreen; import net.minecraft.client.gui.widget.AbstractButtonWidget; import net.minecraft.client.gui.widget.ButtonWidget; import net.minecraft.text.LiteralText;
import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.Shadow; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(GameMenuScreen.class) public abstract class GameMenuScreenMixin {
 @Shadow public int height;
 @Shadow protected abstract <T extends AbstractButtonWidget> T addButton(T button);
 @Inject(method="init",at=@At("TAIL")) private void nopause$addToggleButton(CallbackInfo ci){this.addButton(new ButtonWidget(8,this.height-28,120,20,label(),button->{NoPauseConfig.toggle();button.setMessage(label());}));}
 private static LiteralText label(){return new LiteralText("NoPause: "+(NoPauseConfig.isEnabled()?"ON":"OFF"));}
}
