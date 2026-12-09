package utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String CONFIG_PATH = "./src/test/resources/config.properties";

    static {
        try (FileReader file = new FileReader(CONFIG_PATH)) {
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties from " + CONFIG_PATH, e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}