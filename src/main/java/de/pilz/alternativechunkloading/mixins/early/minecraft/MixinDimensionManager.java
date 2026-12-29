package de.pilz.alternativechunkloading.mixins.early.minecraft;

import net.minecraftforge.common.DimensionManager;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import de.pilz.alternativechunkloading.configuration.ConfigAutoUnloadChunks;

@Mixin(DimensionManager.class)
public class MixinDimensionManager {

    @WrapMethod(method = "shouldLoadSpawn", remap = false)
    private static boolean shouldLoadSpawn(int dim, Operation<Boolean> original) {
        if (ConfigAutoUnloadChunks.ignoreSpawnConfig
            && !ConfigAutoUnloadChunks.ignoreSpawnConfig_isDimensionBlacklisted(dim)) {
            return false;
        }
        return original.call(dim);
    }
}
