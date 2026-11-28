package de.crystalf;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Kleiner Einstellungs-Bildschirm mit einem An/Aus-Knopf. */
public class CrystalFConfigScreen extends Screen {

    private final Screen parent;

    public CrystalFConfigScreen(Screen parent) {
        super(Component.literal("Crystal F Offhand"));
        this.parent = parent;
    }

    private static Component toggleLabel() {
        return Component.literal("Offhand mit F im Inventar: "
                + (CrystalFConfig.isEnabled() ? "AN" : "AUS"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 2 - 24;

        this.addRenderableWidget(
                Button.builder(toggleLabel(), button -> {
                    CrystalFConfig.setEnabled(!CrystalFConfig.isEnabled());
                    button.setMessage(toggleLabel());
                }).bounds(centerX - 120, y, 240, 20).build()
        );

        this.addRenderableWidget(
                Button.builder(Component.literal("Fertig"), button -> this.onClose())
                        .bounds(centerX - 120, y + 28, 240, 20).build()
        );
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreenAndShow(this.parent);
    }
}
