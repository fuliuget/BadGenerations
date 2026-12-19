package com.fuliuget.badgenerations.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class CommonConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLE_OPTIMIZATION;
    
    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        
        builder.push("general");
        ENABLE_OPTIMIZATION = builder
            .comment("Enable chunk copying optimization for flat worlds without structures")
            .define("enableOptimization", true);
        builder.pop();
        
        SPEC = builder.build();
    }
}