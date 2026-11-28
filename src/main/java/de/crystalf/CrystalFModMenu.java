package de.crystalf;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

/** Haengt den Einstellungs-Knopf der Mod in Mod Menu ein. */
public class CrystalFModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return CrystalFConfigScreen::new;
    }
}
