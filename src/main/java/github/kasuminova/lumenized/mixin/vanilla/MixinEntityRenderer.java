package github.kasuminova.lumenized.mixin.vanilla;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import gregtech.client.utils.BloomEffectUtil;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockRenderLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderer.class)
@SuppressWarnings("MethodMayBeStatic")
public class MixinEntityRenderer {

    /**
     * Replaces the translucent pass: {@link BloomEffectUtil#renderBloomBlockLayer} renders the layer itself.
     */
    @WrapOperation(
            method = "renderWorldPass",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/RenderGlobal;renderBlockLayer(Lnet/minecraft/util/BlockRenderLayer;DILnet/minecraft/entity/Entity;)I",
                    ordinal = 3
            )
    )
    private int renderBloomWithTranslucent(final RenderGlobal renderGlobal,
                                           final BlockRenderLayer layer,
                                           final double partialTicks,
                                           final int pass,
                                           final Entity entity,
                                           final Operation<Integer> original) {
        BloomEffectUtil.storeCommonGlStates();
        int result = BloomEffectUtil.renderBloomBlockLayer(renderGlobal, layer, partialTicks, pass, entity);
        BloomEffectUtil.restoreCommonGlStates();
        return result;
    }

}
