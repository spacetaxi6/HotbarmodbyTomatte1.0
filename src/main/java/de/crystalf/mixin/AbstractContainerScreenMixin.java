package de.crystalf.mixin;

import de.crystalf.CrystalFConfig;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {

    // 70 = Taste F (GLFW_KEY_F). Hier aendern, falls du mal eine andere willst.
    private static final int OFFHAND_KEY = 70;

    @Shadow
    protected Slot hoveredSlot;

    @Shadow
    protected abstract void slotClicked(Slot slot, int slotId, int mouseButton, ContainerInput type);

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void crystalf$offhandOnF(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        // Per Mod Menu ausgeschaltet?
        if (!CrystalFConfig.isEnabled()) {
            return;
        }

        if (event.key() != OFFHAND_KEY) {
            return;
        }

        AbstractContainerScreen<?> self = (AbstractContainerScreen<?>) (Object) this;

        // Nicht stoeren, wenn man in ein Textfeld tippt (z. B. Creative-Suche)
        if (self.getFocused() instanceof EditBox) {
            return;
        }

        // Nur wenn man ein Item anvisiert und nichts am Cursor haengt
        if (this.hoveredSlot == null || !self.getMenu().getCarried().isEmpty()) {
            return;
        }

        // Button 40 = Offhand-Slot
        this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, 40, ContainerInput.SWAP);
        cir.setReturnValue(true);
    }
}
