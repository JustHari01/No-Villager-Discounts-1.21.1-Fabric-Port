package dev.justhari.discounts;

import com.google.gson.GsonBuilder;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.io.IOException;

public final class Discounts implements ModInitializer {
    public static Discounts settings = new Discounts();
    public boolean disableCureDiscount = true;
    public float nerfCureDiscount = 0;
    public boolean disableHeroOfTheVillage = true;
    public float nerfHeroOfTheVillage = 0;
    public boolean capCureAtempts = true;
    public int maxCureAttempts = 1;

    public void onInitialize() {
        var path = FabricLoader.getInstance().getConfigDir().resolve("no_villager_cure_discount.json");
        var gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            if (!Files.exists(path)) Files.writeString(path, gson.toJson(settings));
            var loaded = gson.fromJson(Files.readString(path), Discounts.class);
            if (loaded == null) throw new IllegalArgumentException("Empty config: " + path);
            loaded.nerfCureDiscount = Math.clamp(loaded.nerfCureDiscount, 0f, 1f);
            loaded.nerfHeroOfTheVillage = Math.clamp(loaded.nerfHeroOfTheVillage, 0f, 1f);
            settings = loaded;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + path, e);
        }
    }
}
