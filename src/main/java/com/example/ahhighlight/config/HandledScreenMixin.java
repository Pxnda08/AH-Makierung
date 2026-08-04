package com.example.ahhighlight.mixin;

import com.example.ahhighlight.AhHighlightMod;
import com.example.ahhighlight.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {

    @Inject(method = "drawSlot", at = @At("HEAD"))
    private void onDrawSlot(DrawContext context, Slot slot, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || !slot.hasStack()) return;

        HandledScreen<?> screen = (HandledScreen<?>) (Object) this;
        String title = screen.getTitle().getString().toLowerCase();

        if (title.contains("auction") || title.contains("auktionshaus") || title.contains("ah")) {
            ItemStack stack = slot.getStack();
            String playerName = client.getPlayer().getName().getString();

            if (isMyAuction(stack, playerName)) {
                if (!AhHighlightMod.cachedMyAuctions.contains(stack)) {
                    AhHighlightMod.cachedMyAuctions.add(stack);
                }

                int x = slot.x;
                int y = slot.y;

                context.fill(x, y, x + 16, y + 16, ModConfig.INSTANCE.getHighlightColor());
                context.drawBorder(x - 1, y - 1, 18, 18, ModConfig.INSTANCE.getBorderColor());
            }
        }
    }

    private boolean isMyAuction(ItemStack stack, String playerName) {
        if (stack.hasNbt() && stack.getNbt().contains("display")) {
            String nbtData = stack.getNbt().getCompound("display").toString();
            return nbtData.toLowerCase().contains(playerName.toLowerCase());
        }
        return false;
    }
}
