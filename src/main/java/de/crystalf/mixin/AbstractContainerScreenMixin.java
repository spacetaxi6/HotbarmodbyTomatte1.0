package de.crystalf.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Im offenen Inventar (und allen Container-Screens):
 * F druecken -> Item unter dem Mauszeiger geht in die Offhand.
 * Ausserhalb von Screens aendert die Mod nichts, dort gilt deine normale Steuerung.
 */
@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {

    // Taste hier aendern, falls du mal eine andere willst
    private static final int OFFHAND_KEY = GLFW.GLFW_KEY_F;

    @Shadow
    protected Slot hoveredSlot;

    @Shadow
    protected abstract void slotClicked(Slot slot, int slotId, int mouseButton, ClickType type);

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void crystalf$offhandOnF(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (event.key() != OFFHAND_KEY) {
            return;
        }

        AbstractContainerScreen<?> self = (AbstractContainerScreen<?>) (Object) this;

        // Nicht stoeren, wenn man gerade in ein Textfeld tippt (z. B. Creative-Suche)
        if (self.getFocused() instanceof EditBox) {
            return;
        }

        // Nur wenn man ein Item anvisiert und nichts am Cursor haengt
        if (this.hoveredSlot == null || !self.getMenu().getCarried().isEmpty()) {
            return;
        }

        // Button 40 = Offhand-Slot
        this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, 40, ClickType.SWAP);
        cir.setReturnValue(true);
    }
}
