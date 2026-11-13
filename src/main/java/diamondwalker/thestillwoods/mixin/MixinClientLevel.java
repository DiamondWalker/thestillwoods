package diamondwalker.thestillwoods.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import diamondwalker.thestillwoods.common.registry.StillwoodsDimensions;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientLevel.class)
public class MixinClientLevel {
    @ModifyReturnValue(method = "getSkyDarken", at = @At("RETURN"))
    private float darkenStillwoodsSky(float original, @Local(ordinal = 2) float f1) {
        if (((ClientLevel)(Object)this).dimension().equals(StillwoodsDimensions.STILLWOODS_LEVEL_KEY)) {
            return f1 * 0.2f;
        }

        return original;
    }
}
