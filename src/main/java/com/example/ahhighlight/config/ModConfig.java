package com.example.ahhighlight.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class ModConfig {
    private static final File FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "ah_highlight.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public boolean enableGlint = true;
    public String highlightColorHex = "80AEC6CF"; // Pastellblau ARGB (~50% Alpha)
    public String borderColorHex = "FFAEC6CF";    // Pastellblau Rahmen

    public static ModConfig INSTANCE = load();

    public static ModConfig load() {
        if (FILE.exists()) {
            try (FileReader reader = new FileReader(FILE)) {
                return GSON.fromJson(reader, ModConfig.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ModConfig config = new ModConfig();
        config.save();
        return config;
    }

    public void save() {
        try (FileWriter writer = new FileWriter(FILE)) {
            GSON.toJson(this, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getHighlightColor() {
        return (int) Long.parseLong(highlightColorHex, 16);
    }

    public int getBorderColor() {
        return (int) Long.parseLong(borderColorHex, 16);
    }
}
