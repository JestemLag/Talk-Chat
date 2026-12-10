package me.jestem.talk_chat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

import java.io.*;
import java.nio.file.Path;

public class Config {
    public static class SoundSettings {
        public String sound;
        public int delay;

        public SoundSettings() {}

        public SoundSettings(String sound, int delay) {
            this.sound = sound;
            this.delay = delay;
        }
    }

    public boolean enabled = true;
    public SoundSettings type = new SoundSettings("minecraft:block.note_block.hat", 100);
    public SoundSettings delete = new SoundSettings("minecraft:entity.player.hurt", 100);

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("talkchat.json");
    public static Config config = new Config();

    public static void save() {
        try (Writer writer = new FileWriter(CONFIG_PATH.toFile())) {
            GSON.toJson(config, writer);
        } catch (IOException | JsonParseException e) {
            config = new Config();
            save();
            System.err.println("[TalkChat] An error occurred! Resetting config to default");
            e.printStackTrace();
        }
    }

    public static void load() {
        try (Reader reader = new FileReader(CONFIG_PATH.toFile())) {
            config = GSON.fromJson(reader, Config.class);
        } catch (IOException e) {
            save();
        }
    }

    public Holder<SoundEvent> getSound(String string) {
        try {
            Identifier id = Identifier.parse(string);
            SoundEvent sevent = BuiltInRegistries.SOUND_EVENT
                    .getOptional(id)
                    .orElseGet(() -> SoundEvent.createVariableRangeEvent(id));
            return Holder.direct(sevent);
        } catch(Exception e) {
            System.err.println("[TalkChat] Failed to load sound " + string);
            e.printStackTrace();
            return SoundEvents.NOTE_BLOCK_HAT;
        }
    }
}
