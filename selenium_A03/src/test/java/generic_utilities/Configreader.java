package generic_utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configreader {

    public static Properties loadProperties(String fileName) throws IOException {
        FileInputStream fis = new FileInputStream("‪C:\\Users\\rames\\OneDrive\\Documents\\prop.properties");
        Properties prop = new Properties();
        prop.load(fis);
        fis.close();
        return prop;
    }

    public static String getBrowser() throws IOException {
        return loadProperties("config.properties").getProperty("browser");
    }

    public static String getUrl() throws IOException {
        return loadProperties("config.properties").getProperty("url");
    }

    public static String getUsername() throws IOException {
        return loadProperties("testdata.properties").getProperty("username");
    }

    public static String getPassword() throws IOException {
        return loadProperties("testdata.properties").getProperty("password");
    }
}
