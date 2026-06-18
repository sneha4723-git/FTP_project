package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesCache {
    private static final Properties properties = new Properties();

    static {
        try {
            InputStream inputStream = PropertiesCache.class.getClassLoader().getResourceAsStream("config.properties");
            try {
                if (inputStream != null) {
                    properties.load(inputStream);
                } else {
                    throw new IOException("config.properties file not found in classpath");
                }
                if (inputStream != null)
                    inputStream.close();
            } catch (Throwable throwable) {
                if (inputStream != null)
                    try {
                        inputStream.close();
                    } catch (Throwable throwable1) {
                        throwable.addSuppressed(throwable1);
                    }
                throw throwable;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}

