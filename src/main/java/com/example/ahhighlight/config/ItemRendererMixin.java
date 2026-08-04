package com.example.ahhighlight.mixin;

import com.example.ahhighlight.config.ModConfig;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.item.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @ModifyArg(
            method = "renderGlint",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumerProvider;getBuffer(Lnet/minecraft/client/render/RenderLayer;)Lnet/minecraft/client/render/VertexConsumer;"),
            index = 0
    )
    private RenderLayer overrideGlintColor(RenderLayer layer) {
        if (ModConfig.INSTANCE.enableGlint) {
            return RenderLayer.getDirectGlint();
        }
        return layer;
    }
}
