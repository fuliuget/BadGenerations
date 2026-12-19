package com.fuliuget.badgenerations;

import com.fuliuget.badgenerations.config.CommonConfig;
import com.fuliuget.badgenerations.handler.ChunkGenerationHandler;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(BadGenerations.MODID)
public class BadGenerations {
    public static final String MODID = "badgenerations";
    public static final Logger LOGGER = LogUtils.getLogger();
    
    public BadGenerations() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        
        modEventBus.addListener(this::onConstruct);
        
        modEventBus.addListener(ChunkGenerationHandler::onCommonSetup);
        MinecraftForge.EVENT_BUS.addListener(ChunkGenerationHandler::onChunkLoad);
        
        LOGGER.info("BadGenerations initialized - Ready to copy some chunks!");
    }

    private void onConstruct(FMLConstructModEvent event) {
        new ModConfig(ModConfig.Type.COMMON, CommonConfig.SPEC, ModLoadingContext.get().getActiveContainer());
    }
}