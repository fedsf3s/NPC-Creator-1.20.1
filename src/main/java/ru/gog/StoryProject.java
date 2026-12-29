package ru.gog;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Local story project data. Projects are stored in the user's config folder. */
public final class StoryProject {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FMLPaths.CONFIGDIR.get().resolve("storymaker").resolve("project.json");

    public String title = "Новая история";
    public String description = "Описание сюжета";
    public String chapter = "Глава 1";
    public String script = "// Сценарий StoryMaker\n";
    public List<String> nodes = new ArrayList<>();
    public String characterName = "Главный герой";
    public String skinPath = "";
    public String emotion = "Нейтральная";
    public String animation = "Ожидание";
    public List<String> timeline = new ArrayList<>();

    private static StoryProject current;

    private StoryProject() {}

    public static StoryProject current() {
        if (current == null) current = load();
        return current;
    }

    public static StoryProject load() {
        try {
            if (Files.exists(FILE)) {
                StoryProject loaded = GSON.fromJson(Files.readString(FILE, StandardCharsets.UTF_8), StoryProject.class);
                if (loaded != null) {
                    if (loaded.nodes == null) loaded.nodes = new ArrayList<>();
                    if (loaded.timeline == null) loaded.timeline = new ArrayList<>();
                    if (loaded.script == null) loaded.script = "";
                    return loaded;
                }
            }
        } catch (Exception exception) {
            System.err.println("[StoryMaker] Не удалось загрузить проект: " + exception.getMessage());
        }
        return new StoryProject();
    }

    public boolean save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this), StandardCharsets.UTF_8);
            current = this;
            return true;
        } catch (IOException exception) {
            System.err.println("[StoryMaker] Не удалось сохранить проект: " + exception.getMessage());
            return false;
        }
    }
}
