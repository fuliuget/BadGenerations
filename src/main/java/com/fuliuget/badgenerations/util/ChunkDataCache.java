package com.fuliuget.badgenerations.util;

import com.fuliuget.badgenerations.BadGenerations;
import com.fuliuget.badgenerations.config.CommonConfig;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class ChunkDataCache {
    private static final Map<FlatLevelSource, CachedFlatTemplate> TEMPLATES =
        Collections.synchronizedMap(new WeakHashMap<>());
    private static final AtomicLong COPIED_CHUNKS = new AtomicLong(0);

    private record CachedFlatTemplate(BlockState[][] sectionBlocks, int topSectionIndex) {}

    public static boolean tryApplyFastNoise(FlatLevelSource source, ChunkAccess target) {
        CachedFlatTemplate template = TEMPLATES.get(source);
        if (template == null) {
            return false;
        }

        if (template.topSectionIndex() >= 0) {
            LevelChunkSection[] targetSections = target.getSections();
            BlockState[][] sourceSections = template.sectionBlocks();

            for (int i = 0; i <= template.topSectionIndex(); i++) {
                BlockState[] blocks = sourceSections[i];
                if (blocks == null) {
                    continue;
                }

                LevelChunkSection targetSection = targetSections[i];
                int idx = 0;
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {
                        for (int x = 0; x < 16; x++) {
                            BlockState state = blocks[idx++];
                            if (!state.isAir()) {
                                targetSection.setBlockState(x, y, z, state, false);
                            }
                        }
                    }
                }
                targetSection.recalcBlockCounts();
            }
        }

        Heightmap.primeHeightmaps(target, target.getStatus().heightmapsAfter());

        long count = COPIED_CHUNKS.incrementAndGet();
        if (CommonConfig.DEBUG_LOGGING.get() && count % 500 == 0) {
            BadGenerations.LOGGER.info("[BadGenerations] generated {} superflat chunks via Mixin", count);
        }

        return true;
    }

    public static void cacheTemplateIfAbsent(FlatLevelSource source, ChunkAccess firstChunk) {
        if (TEMPLATES.containsKey(source)) {
            return;
        }

        LevelChunkSection[] sections = firstChunk.getSections();
        BlockState[][] snapshots = new BlockState[sections.length][];
        int highestNonEmpty = -1;

        for (int i = 0; i < sections.length; i++) {
            LevelChunkSection section = sections[i];
            if (section != null && !section.hasOnlyAir()) {
                BlockState[] blocks = new BlockState[4096];
                int idx = 0;
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {
                        for (int x = 0; x < 16; x++) {
                            blocks[idx++] = section.getBlockState(x, y, z);
                        }
                    }
                }
                snapshots[i] = blocks;
                highestNonEmpty = i;
            }
        }

        CachedFlatTemplate created = new CachedFlatTemplate(snapshots, highestNonEmpty);
        if (TEMPLATES.putIfAbsent(source, created) == null) {
            BadGenerations.LOGGER.info(
                "[BadGenerations] Mixin template cached at {} (Active sections: {})",
                firstChunk.getPos(),
                highestNonEmpty + 1
            );
        }
    }
}
