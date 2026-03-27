package BaseFiles;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class ConfigReader {
    private static JsonNode root;

    public static JsonNode config() {
        if (root != null) return root;

        try (InputStream is = ConfigReader.class.getClassLoader()
                .getResourceAsStream("jsonFiles/common.json")) {

            if (is == null) {
                throw new RuntimeException("common.json bulunamadı: src/test/resources/jsonFiles/common.json");
            }

            root = new ObjectMapper().readTree(is);
            return root;

        } catch (Exception e) {
            throw new RuntimeException("common.json okunamadı: " + e.getMessage(), e);
        }
    }

    public static String baseUrl() {
        JsonNode node = config().get("baseUrl");
        if (node == null) throw new RuntimeException("common.json içinde baseUrl yok");
        return node.asText();
    }

    public static long implicitSec() {
        JsonNode timeouts = config().get("timeouts");
        if (timeouts == null) return 0; // default
        JsonNode node = timeouts.get("implicitSec");
        return node == null ? 0 : node.asLong();
    }

    public static long explicitSec() {
        JsonNode timeouts = config().get("timeouts");
        if (timeouts == null) return 10; // default
        JsonNode node = timeouts.get("explicitSec");
        return node == null ? 10 : node.asLong();
    }
}