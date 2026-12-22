package github.kasuminova.lumenized.mixin.distanthorizons;

import com.seibel.distanthorizons.common.wrappers.block.BiomeWrapper;
import com.seibel.distanthorizons.core.wrapperInterfaces.world.IClientLevelWrapper;
import net.minecraft.init.Biomes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * LOD data can contain columns without a biome. A single such column makes Distant Horizons stop tinting the block
 * (grass, leaves) until the game is restarted, so use plains for it instead.
 */
@Mixin(targets = "com.seibel.distanthorizons.common.wrappers.block.ClientBlockStateColorCache", remap = false)
public class ClientBlockStateColorCacheMixin {

    @Final
    @Shadow
    private IClientLevelWrapper clientLevelWrapper;

    @ModifyVariable(method = "getColor", at = @At("HEAD"), argsOnly = true, remap = false)
    private BiomeWrapper lumenized$replaceMissingBiome(BiomeWrapper wrapper) {
        if (wrapper != null && wrapper.biome != null) return wrapper;
        return BiomeWrapper.getBiomeWrapper(Biomes.PLAINS, this.clientLevelWrapper);
    }
}
