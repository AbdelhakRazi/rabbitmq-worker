package org.example;

public class Constants {
    private Constants() {}

    public static final String EXCHANGE_NAME = getEnvOrDefault("EXCHANGE_NAME", "worker-exchange");
    public static final String ROUTING_KEY = getEnvOrDefault("ROUTING_KEY", "rabbit.orange.big");
    public static final String RABBITMQ_USERNAME = getEnvOrDefault("RABBITMQ_USERNAME", "guest");
    public static final String RABBITMQ_PASSWORD = getEnvOrDefault("RABBITMQ_PASSWORD", "guest");
    public static final String RABBITMQ_HOST = getEnvOrDefault("RABBITMQ_HOST", "localhost");
    public static final int RABBITMQ_PORT = Integer.parseInt(getEnvOrDefault("RABBITMQ_PORT", "5672"));

    private static String getEnvOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value != null) ? value : defaultValue;
    }
}
