package com.example.ahhighlight;

import com.example.ahhighlight.config.ModConfig;
import com.example.ahhighlight.gui.MyAuctionsScreen;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class AhHighlightMod implements ClientModInitializer {

    public static List<ItemStack> cachedMyAuctions = new ArrayList<>();

    @Override
    public void onInitializeClient() {
        net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            registerCommands(dispatcher);
        });
    }

    private void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal("ah")
            .then(ClientCommandManager.literal("me").executes(context -> {
                MinecraftClient client = MinecraftClient.getInstance();
                client.execute(() -> client.setScreen(new MyAuctionsScreen(cachedMyAuctions)));
                return 1;
            }))
            .then(ClientCommandManager.literal("toggleglint").executes(context -> {
                ModConfig.INSTANCE.enableGlint = !ModConfig.INSTANCE.enableGlint;
                ModConfig.INSTANCE.save();
                context.getSource().sendFeedback(Text.literal("§aGlint-Effekt ist jetzt: " + (ModConfig.INSTANCE.enableGlint ? "AN" : "AUS")));
                return 1;
            }))
        );
    }
}
