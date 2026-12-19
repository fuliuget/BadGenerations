package com.fuliuget.badgenerations.util;

import com.fuliuget.badgenerations.BadGenerations;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

public class ChunkDataCache {
    private static LevelChunk templateChunk = null;

    public static void handleChunk(LevelChunk chunk) {
        if (templateChunk == null) {
            BadGenerations.LOGGER.info("[BadGenerations] Optimization active! Template saved at {} (Surface Y={})", 
                chunk.getPos(), 
                chunk.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE, 8, 8));
            templateChunk = chunk;
        } else {
            copyBlocks(templateChunk, chunk);
        }
    }

    private static void copyBlocks(LevelChunk source, LevelChunk target) {
        int surfaceY = source.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.WORLD_SURFACE, 8, 8);
        
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                for (int y = -64; y <= surfaceY + 5; y++) {
                    BlockPos localPos = new BlockPos(x, y, z);
                    BlockState state = source.getBlockState(localPos);
                    
                    if (!state.isAir()) {
                        target.setBlockState(localPos, state, false);
                    }
                }
            }
        }
    }
}