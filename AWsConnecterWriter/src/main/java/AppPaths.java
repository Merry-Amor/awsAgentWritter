import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class AppPaths {

    private AppPaths() {
    }

    public static Path getConfigDirectory() {
        String os = System.getProperty("os.name");

        System.out.println(os);

        Path configDir;

        if (os.contains("Mac")) {
            configDir = Paths.get(System.getProperty("user.home"), "Library", "Application Support", "AWsConnecterWriter");
        } else if (os.contains("Windows")) {
            configDir = Paths.get(System.getenv("APPDATA"), "AWsConnecterWriter");
        } else {
            configDir = Paths.get(System.getProperty("user.home"), ".config", "AWsConnecterWriter");
        }

        if (!Files.exists(configDir)) {
            try {
                Files.createDirectories(configDir);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return configDir;
    }

    public static Path getConfigFile() {
        return getConfigDirectory().resolve("config.json");
    }
}