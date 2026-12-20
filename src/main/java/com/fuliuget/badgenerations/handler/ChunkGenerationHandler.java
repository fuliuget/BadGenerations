package com.fuliuget.badgenerations.handler;

import com.fuliuget.badgenerations.BadGenerations;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

public class ChunkGenerationHandler {
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        BadGenerations.LOGGER.info("[BadGenerations] Mixin-based Superflat optimization active");
    }
}
