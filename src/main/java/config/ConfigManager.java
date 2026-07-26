package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        //java has a way of searching the file, reading the file and closing the fil
        try(InputStream inputStream = ConfigManager.class.
                    getClassLoader().
                    getResourceAsStream("config.properties")){

            if(inputStream==null){
                throw new IllegalStateException("Configuration file 'config.properties' not found in classpath.");
            }

            properties.load(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException("Failed to load configuration file.",exception);
        }

    }


    //used to provided access to the content in properties,, provides controlled access
    public static Properties getProperties(){
        return properties;
    }

}
