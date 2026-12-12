package ConfigManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationManager {
    //File Name - Config.properties File and Properties file
    private static final String CONFIG_FILE = "config.properties";
    private static final Properties properties = new Properties();

    static{
        try(FileInputStream input = new FileInputStream(CONFIG_FILE)){
            properties.load(input);
        }catch(IOException e){
            throw new IllegalStateException("Could not read "+CONFIG_FILE, e);
        }
    }

    public static String getProperty(String key){
        String systemProperties = System.getProperty(key);
        return (systemProperties!=null && !systemProperties.isEmpty()) ? systemProperties : properties.getProperty(key);
    }

    public static String getBrowser(){
        return getProperty("browser");
    }

    public static String getURL(){
        return getProperty("QAURL");
    }

    public static boolean getHeadless(){
        return Boolean.parseBoolean(getProperty("headless"));
    }

    //Record a Playwright trace per scenario into traces/. Default false
    public static boolean getTrace(){
        return Boolean.parseBoolean(getProperty("trace"));
    }

    //Maximum time in ms Playwright waits for any locator or page wait. Default 30000
    public static double getTimeout(){
        String value = getProperty("timeout");
        return value==null ? 30000 : Double.parseDouble(value.trim());
    }

    public static String getAPIURL(){return getProperty("APIURL");}
}
