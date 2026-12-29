package utils;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    Properties prop;

    public ConfigReader() throws Exception {
        // 1. File ko khola
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop = new Properties();
        prop.load(fis); // 2. File ko load kiya
    }

    public String getUrl() {
        return prop.getProperty("url");
    }
}