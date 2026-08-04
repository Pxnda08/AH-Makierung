package com.example.ahhighlight.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

public class ModMenuApiImpl implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ModConfig config = ModConfig.INSTANCE;

            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Text.literal("AH Highlight Einstellungen"));

            ConfigCategory general = builder.getOrCreateCategory(Text.literal("Allgemein"));
            ConfigEntryBuilder entryBuilder = builder.entryBuilder();

            general.addEntry(entryBuilder.startBooleanToggle(Text.literal("Weißen Glint aktivieren"), config.enableGlint)
                    .setDefaultValue(true)
                    .setSaveConsumer(newValue -> config.enableGlint = newValue)
                    .build());

            general.addEntry(entryBuilder.startColorField(Text.literal("Hintergrundfarbe (RGB)"), config.getHighlightColor() & 0x00FFFFFF)
                    .setDefaultValue(0xAEC6CF)
                    .setSaveConsumer(newColor -> config.highlightColorHex = String.format("80%06X", (newColor & 0xFFFFFF)))
                    .build());

            general.addEntry(entryBuilder.startColorField(Text.literal("Rahmenfarbe (RGB)"), config.getBorderColor() & 0x00FFFFFF)
                    .setDefaultValue(0xAEC6CF)
                    .setSaveConsumer(newColor -> config.borderColorHex = String.format("FF%06X", (newColor & 0xFFFFFF)))
                    .build());

            builder.setSavingRunnable(config::save);
            return builder.build();
        };
    }
}
