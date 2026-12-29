package de.pilz.alternativechunkloading.configuration;

import com.gtnewhorizon.gtnhlib.config.Config;

import de.pilz.alternativechunkloading.AlternativeChunkloading;

@Config(modid = AlternativeChunkloading.MODID, category = "auto_unload_chunks")
public class ConfigAutoUnloadChunks {

    @Config.Comment("Ignores the spawn config by passen 'false' at the 'shouldLoadSpawn' method.")
    @Config.DefaultBoolean(true)
    public static boolean ignoreSpawnConfig;

    @Config.Comment("Dimensions that should be ignored for ignoreSpawnConfig.")
    @Config.DefaultIntList({ 0 })
    public static int[] dimensionBlacklist_ignoreSpawnConfig;

    @Config.Comment("Tread \"dimensionBlacklist_ignoreSpawnConfig\" as whitelist.")
    @Config.DefaultBoolean(false)
    public static boolean dimensionBlacklistAsWhitelist_ignoreSpawnConfig;

    public static boolean ignoreSpawnConfig_isDimensionBlacklisted(int dim) {
        for (int test : dimensionBlacklist_ignoreSpawnConfig) {
            if (test == dim) {
                return !dimensionBlacklistAsWhitelist_ignoreSpawnConfig;
            }
        }
        return dimensionBlacklistAsWhitelist_ignoreSpawnConfig;
    }
}
