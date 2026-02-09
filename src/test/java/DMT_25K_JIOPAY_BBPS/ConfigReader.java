package DMT_25K_JIOPAY_BBPS;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.Arrays;
import java.util.List;

public class ConfigReader {

    private static Properties prop = new Properties();

    static {
        try {
            FileInputStream fis =
                    new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("config.properties not found");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

    // ✅ ADD THIS METHOD
    public static List<String> getList(String key) {
        return Arrays.asList(get(key).split(","));
    }
}
