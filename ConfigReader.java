package org.example.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

        private static Properties prop = new Properties();

        public static void load() {
            try {
                FileInputStream fis = new FileInputStream("src/test/resources/config/dev.properties");
                prop.load(fis);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        public static String get(String key) {
            return prop.getProperty(key);
        }

    public void quit() {
    }
}


