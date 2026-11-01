package net.quedoom.thicc_farming.api.config;

import net.darkhax.pricklemc.common.api.config.ConfigManager;
import net.darkhax.pricklemc.common.impl.PrickleMod;

public class ThiccConfigManager extends QTConfigManager {
    private static final String CONFIG_ID = "thiccfarming";
    public static ThiccConfig CONFIG = firstLoad(CONFIG_ID, new ThiccConfig());

    public static void load() {
        CONFIG = ConfigManager.load(CONFIG_ID, new ThiccConfig());
    }

    public static void init() {
        PrickleMod.LOG.info("Loading configs for Thicc Crops...");
    }

}
