package com.example.finalwork.utils;

import java.io.IOException;
import java.io.StringReader;
import java.util.Properties;
import ohos.aafwk.ability.AbilitySlice;

/** Local developer configuration; the populated file is excluded from Git. */
public final class WeatherConfig {
    private WeatherConfig() { }

    public static String getApiKey(AbilitySlice context) {
        try {
            String content = RawFileUtils.readRawFile(context, "weather.local.properties");
            Properties properties = new Properties();
            properties.load(new StringReader(content));
            return properties.getProperty("JUHE_API_KEY", "").trim();
        } catch (IOException | RuntimeException exception) {
            return "";
        }
    }
}
