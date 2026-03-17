package framework.config;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

public class ConfigReader {

    private static final Map<String, Object> config = loadConfig();

    private static Map<String, Object> loadConfig() {
        Yaml yaml = new Yaml();

        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("test-data.yaml")) {

            if (inputStream == null) {
                throw new RuntimeException("test-data.yaml file not found");
            }

            return yaml.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load test-data.yaml", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static String get(String key) {
        String[] keys = key.split("\\.");
        Object value = config;

        for (String part : keys) {
            value = ((Map<String, Object>) value).get(part);
        }

        return value.toString();
    }
}