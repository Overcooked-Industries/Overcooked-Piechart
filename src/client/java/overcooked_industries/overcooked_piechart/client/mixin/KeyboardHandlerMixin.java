package overcooked_industries.overcooked_piechart.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(KeyboardHandler.class)
public class KeyboardHandlerMixin {
	@WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/input/KeyEvent;getDigit()I"), method = "keyPress")
	private int allowMultipleDigitsWhenPressingCTRL(KeyEvent instance, Operation<Integer> original) {
		int mod_add_value = 0;
		//TODO: Un-hardcode this keybind
		if (InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), GLFW.GLFW_KEY_LEFT_CONTROL)) {
			mod_add_value += 10;
		}
		return original.call(instance) < 0 ? -1 : original.call(instance) + mod_add_value;
	}
}