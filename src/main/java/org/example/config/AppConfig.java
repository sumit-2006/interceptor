package org.example.config;

public class AppConfig {
    public static final int HTTP_PORT = 8080;

    // Keys (Ideally fetch these from Env Variables)
    public static final String GITHUB_TOKEN = "YOUR_GITHUB_PAT";
    public static final String WEATHER_KEY = "YOUR_OPENWEATHER_KEY";

    public static final String GITHUB_BASE_URL = "https://api.github.com";
    public static final String WEATHER_BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
}