package net.quedoom.thicc_farming.api.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;

public class ThiccModMenuApi extends QTModMenuApi {
    @Override
    protected ConfigScreenFactory<?> getConfigScreenFactory() {
        return ThiccOptionsScreen::new;
    }
}
