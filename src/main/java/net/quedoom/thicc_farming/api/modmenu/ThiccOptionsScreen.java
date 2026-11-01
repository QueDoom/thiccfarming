package net.quedoom.thicc_farming.api.modmenu;

import net.minecraft.client.gui.screens.Screen;
import net.quedoom.thicc_farming.ThiccFarming;
import net.quedoom.thicc_farming.api.config.ThiccConfig;
import net.quedoom.thicc_farming.api.config.ThiccConfigManager;

public class ThiccOptionsScreen extends QTOptionsScreen<ThiccConfig> {
    public ThiccOptionsScreen(Screen lastScreenDoNotTouch) {
        super(lastScreenDoNotTouch, ThiccFarming.MOD_ID, ThiccConfig.class, ThiccConfigManager.CONFIG);
    }

    @Override
    protected void load(String configName, Class<?> clazz, ThiccConfig config) {
        ThiccConfigManager.load();
    }
}
