package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ConfigLoader {

    private static final String PREFIX = "replace.";

    public static Map<String, String> load(String configName) {
        Map<String, String> result = new HashMap<>();
        try (InputStream in = ConfigLoader.class.getClassLoader().getResourceAsStream(configName)) {
            if (in == null) {
                // попробуем как файл на диске
                java.io.File file = new java.io.File(configName);
                if (!file.exists()) return result;
                try (InputStream fis = new java.io.FileInputStream(file)) {
                    return read(fis);
                }
            }
            return read(in);
        } catch (IOException e) {
            System.err.println("Не удалось прочитать конфиг: " + e.getMessage());
            return result;
        }
    }

    private static Map<String, String> read(InputStream in) throws IOException {
        Properties props = new Properties();
        props.load(in);
        Map<String, String> result = new HashMap<>();
        for (String key : props.stringPropertyNames()) {
            if (key.startsWith(PREFIX)) {
                result.put(key.substring(PREFIX.length()), props.getProperty(key));
            }
        }
        return result;
    }
}