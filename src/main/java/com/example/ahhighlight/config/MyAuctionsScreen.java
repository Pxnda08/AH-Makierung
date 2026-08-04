package com.example.ahhighlight.gui;

import com.example.ahhighlight.config.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.List;

public class MyAuctionsScreen extends Screen {
    private final List<ItemStack> myAuctions;

    public MyAuctionsScreen(List<ItemStack> myAuctions) {
        super(Text.literal("Meine Auktionen Übersicht"));
        this.myAuctions = myAuctions;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);

        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0xFFFFFF);

        if (myAuctions.isEmpty()) {
            context.drawCenteredTextWithShadow(this.textRenderer, "Keine aktiven eigenen Auktionen gefunden!", this.width / 2, this.height / 2, 0xAAAAAA);
            return;
        }

        int startX = (this.width - (9 * 18)) / 2;
        int startY = 50;

        for (int i = 0; i < myAuctions.size(); i++) {
            int row = i / 9;
            int col = i % 9;
            int x = startX + col * 18;
            int y = startY + row * 18;

            ItemStack stack = myAuctions.get(i);

            context.fill(x, y, x + 16, y + 16, ModConfig.INSTANCE.getHighlightColor());
            context.drawBorder(x - 1, y - 1, 18, 18, ModConfig.INSTANCE.getBorderColor());

            context.drawItem(stack, x, y);
            context.drawItemInSlot(this.textRenderer, stack, x, y);

            if (mouseX >= x && mouseX <= x + 16 && mouseY >= y && mouseY <= y + 16) {
                context.drawItemTooltip(this.textRenderer, stack, mouseX, mouseY);
            }
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
