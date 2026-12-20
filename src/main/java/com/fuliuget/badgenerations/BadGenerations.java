package com.fuliuget.badgenerations;

import com.fuliuget.badgenerations.config.CommonConfig;
import com.fuliuget.badgenerations.handler.ChunkGenerationHandler;
import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(BadGenerations.MODID)
public class BadGenerations {
    public static final String MODID = "badgenerations";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BadGenerations() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC);

        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(ChunkGenerationHandler::onCommonSetup);

        LOGGER.info("BadGenerations initialized - Mixin Superflat optimization ready!");
    }
}
