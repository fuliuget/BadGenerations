package com.fuliuget.badgenerations.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class CommonConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLE_OPTIMIZATION;
    public static final ForgeConfigSpec.BooleanValue SKIP_EMPTY_STRUCTURE_CHECKS;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> DIMENSION_WHITELIST;
    public static final ForgeConfigSpec.BooleanValue DEBUG_LOGGING;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("general");

        ENABLE_OPTIMIZATION = builder
            .comment("Enable fast section-based noise generation for Superflat worlds")
            .define("enableOptimization", true);

        SKIP_EMPTY_STRUCTURE_CHECKS = builder
            .comment("Skip neighbor chunk reference scans when structures are disabled in world settings")
            .define("skipEmptyStructureChecks", true);

        DIMENSION_WHITELIST = builder
            .comment("List of dimension IDs where Superflat optimization is allowed")
            .defineListAllowEmpty(
                List.of("dimensionWhitelist"),
                () -> List.of("minecraft:overworld"),
                obj -> obj instanceof String s && s.contains(":")
            );

        DEBUG_LOGGING = builder
            .comment("Log optimization statistics every 500 generated chunks")
            .define("debugLogging", false);

        builder.pop();

        SPEC = builder.build();
    }
}
