package com.autocase.ecom.utils;

public final class Config {

    private Config() {
    }

    public static String baseUrl() {
        String fromEnv = System.getenv("ECOM_BASE_URL");
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv.trim();
        }
        String fromProp = System.getProperty("ecom.baseUrl");
        if (fromProp != null && !fromProp.isBlank()) {
            return fromProp.trim();
        }
        return "http://localhost:5173";
    }

    public static boolean headless() {
        String v = System.getenv("ECOM_HEADLESS");
        if (v == null || v.isBlank()) {
            v = System.getProperty("ecom.headless", "true");
        }
        return Boolean.parseBoolean(v);
    }
}
