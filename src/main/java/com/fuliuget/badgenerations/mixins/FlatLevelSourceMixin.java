package com.fuliuget.badgenerations.mixin;

import com.fuliuget.badgenerations.config.CommonConfig;
import com.fuliuget.badgenerations.util.ChunkDataCache;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Mixin(FlatLevelSource.class)
public class FlatLevelSourceMixin {

    @Inject(method = "fillFromNoise", at = @At("HEAD"), cancellable = true)
    private void badgenerations$fastFillFromNoise(
        Executor executor,
        Blender blender,
        RandomState randomState,
        StructureManager structureManager,
        ChunkAccess chunk,
        CallbackInfoReturnable<CompletableFuture<ChunkAccess>> cir
    ) {
        if (!CommonConfig.ENABLE_OPTIMIZATION.get()) {
            return;
        }

        if (ChunkDataCache.tryApplyFastNoise((FlatLevelSource) (Object) this, chunk)) {
            cir.setReturnValue(CompletableFuture.completedFuture(chunk));
        }
    }

    @Inject(method = "fillFromNoise", at = @At("RETURN"))
    private void badgenerations$cacheFirstChunk(
        Executor executor,
        Blender blender,
        RandomState randomState,
        StructureManager structureManager,
        ChunkAccess chunk,
        CallbackInfoReturnable<CompletableFuture<ChunkAccess>> cir
    ) {
        if (!CommonConfig.ENABLE_OPTIMIZATION.get()) {
            return;
        }

        cir.getReturnValue().thenAccept(generatedChunk ->
            ChunkDataCache.cacheTemplateIfAbsent((FlatLevelSource) (Object) this, generatedChunk)
        );
    }
}
