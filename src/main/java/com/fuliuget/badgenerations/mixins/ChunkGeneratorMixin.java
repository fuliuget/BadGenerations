package com.fuliuget.badgenerations.mixin;

import com.fuliuget.badgenerations.config.CommonConfig;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkGenerator.class)
public class ChunkGeneratorMixin {

    @Inject(method = "createReferences", at = @At("HEAD"), cancellable = true)
    private void badgenerations$skipEmptyReferences(
        WorldGenLevel level,
        StructureManager structureManager,
        ChunkAccess chunk,
        CallbackInfo ci
    ) {
        if (!CommonConfig.ENABLE_OPTIMIZATION.get() || !CommonConfig.SKIP_EMPTY_STRUCTURE_CHECKS.get()) {
            return;
        }

        if ((Object) this instanceof FlatLevelSource) {
            if (!level.getLevel().getServer().getWorldData().worldGenOptions().generateStructures()) {
                ci.cancel();
            }
        }
    }
}

