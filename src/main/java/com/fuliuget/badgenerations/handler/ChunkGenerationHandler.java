package com.fuliuget.badgenerations.handler;

import com.fuliuget.badgenerations.BadGenerations;
import com.fuliuget.badgenerations.config.CommonConfig;
import com.fuliuget.badgenerations.util.ChunkDataCache;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

public class ChunkGenerationHandler {

    public static void onCommonSetup(FMLCommonSetupEvent event) {
        BadGenerations.LOGGER.info("[BadGenerations] Handlers registered successfully");
    }

    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!CommonConfig.ENABLE_OPTIMIZATION.get()) {
            return;
        }

        ChunkAccess chunk = event.getChunk();
        
        if (!event.isNewChunk() || !(chunk instanceof LevelChunk levelChunk)) {
            return;
        }

        ServerLevel level = (ServerLevel) levelChunk.getLevel();
        
        if (!(level.getChunkSource().getGenerator() instanceof FlatLevelSource)) {
            return;
        }

        ChunkDataCache.handleChunk(levelChunk);
    }
}