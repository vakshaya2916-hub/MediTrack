package com.airtribe.meditrack.config;

public class AppConfig {

    private static final AppConfig INSTANCE = new AppConfig();

    private String appName;

    private AppConfig() {
        this.appName = "MediTrack System";
    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public String getAppName() {
        return appName;
    }
}