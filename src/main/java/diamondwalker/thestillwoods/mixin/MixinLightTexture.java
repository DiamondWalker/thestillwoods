package diamondwalker.thestillwoods.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import diamondwalker.thestillwoods.common.registry.StillwoodsDimensions;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LightTexture.class)
public class MixinLightTexture {
    @Expression("? = @(? * 0.95 + 0.05)")
    @ModifyExpressionValue(method = "updateLightTexture", at = @At("MIXINEXTRAS:EXPRESSION"))
    private float darkenSkylight(float og, @Local(ordinal = 1) float skyDarken, @Local ClientLevel level) {
        if (level.dimension().equals(StillwoodsDimensions.STILLWOODS_LEVEL_KEY)) {
            return skyDarken;
        }

        return og;
    }

    @WrapOperation(method = "updateLightTexture", at = @At(value = "INVOKE", target = "Lorg/joml/Vector3f;lerp(Lorg/joml/Vector3fc;F)Lorg/joml/Vector3f;", ordinal = 0))
    private Vector3f modifySkylightColor(Vector3f instance, Vector3fc other, float t, Operation<Vector3f> original, @Local ClientLevel level) {
        if (level.dimension().equals(StillwoodsDimensions.STILLWOODS_LEVEL_KEY)) {
            instance = new Vector3f(0.0f, 0.0f, 1.0f);
        }

        return original.call(instance, other, t);
    }

    @Definition(id = "Vector", type = Vector3f.class)
    @Definition(id = "instance", local = @Local(ordinal = 1, type = Vector3f.class))
    @Definition(id = "lerp", method = "Lorg/joml/Vector3f;lerp(Lorg/joml/Vector3fc;F)Lorg/joml/Vector3f;")
    @Expression("instance.lerp(new Vector(0.75, 0.75, 0.75), 0.04)")
    @WrapOperation(method = "updateLightTexture", at = @At("MIXINEXTRAS:EXPRESSION"))
    private Vector3f trueDarkness(Vector3f instance, Vector3fc other, float t, Operation<Vector3f> original, @Local ClientLevel level, @Local(ordinal = 9) float skyLight, @Local(ordinal = 10) float blockLight) {
        if (level.dimension().equals(StillwoodsDimensions.STILLWOODS_LEVEL_KEY)) {
            float multiplier = Math.max(skyLight / 0.2f, blockLight);
            t *= (0.9f * multiplier + 0.1f);
        }

        return original.call(instance, other, t);
    }

    /*@ModifyVariable(method = "updateLightTexture", at = @At("STORE"), ordinal = 7)
    private float nerfNightVision(float value, @Local ClientLevel level) {
        if (level.dimension().equals(StillwoodsDimensions.STILLWOODS_LEVEL_KEY)) {
            return 0.06f * value;
        }

        return value;
    }*/
}
