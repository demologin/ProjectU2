package com.javarush.khmelov.config;

import lombok.SneakyThrows;

import java.io.FileReader;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

public class ApplicationProperties extends Properties {

    public static final String HIBERNATE_CONNECTION_URL = "hibernate.connection.url";
    public static final String HIBERNATE_CONNECTION_USERNAME = "hibernate.connection.username";
    public static final String HIBERNATE_CONNECTION_PASSWORD = "hibernate.connection.password";
    public static final String HIBERNATE_CONNECTION_DRIVER_CLASS = "hibernate.connection.driver_class";

    private final Properties testProperties = new Properties();

    @SneakyThrows
    public ApplicationProperties() {
        this.load(new FileReader(CLASSES_ROOT + "/application.properties"));
        InputStream inputStream = ApplicationProperties.class.getResourceAsStream(CLASSES_ROOT + "/application-test.properties");
        if (Objects.nonNull(inputStream)) {
            testProperties.load(inputStream);
        }
        scanExternalProperties();
        System.out.println(this);
        try {
            String driver = this.getProperty(HIBERNATE_CONNECTION_DRIVER_CLASS);
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private final Map<String, String> env = System.getenv();

    private void scanExternalProperties() {
        this.forEach((key, value) -> {
            String keyApp = key.toString();
            String valApp = value.toString();
            scanByTestKey(keyApp);
            if (!scanByKey(keyApp)) { //replace from env by KEY
                scanByValue(keyApp, valApp); //replace from evn by variable
            }
        });
    }

    // app.key=${ENV:default} -> replace ENV or default
    private void scanByValue(String keyApp, String valApp) {
        if (valApp.matches("\\$\\{[A-Z_]+?:.+?}")) {
            String[] parts = valApp
                    .replace("${", "")
                    .replace("}", "")
                    .split(":", 2);
            if (parts.length == 1) {
                throw new IllegalArgumentException("inconsistent key '" + keyApp + "'");
            }
            String defaultValue = parts[1];
            String envKey = parts[0].trim().replace('.', '_').toUpperCase();
            String newValue = env.getOrDefault(envKey, defaultValue);
            this.put(keyApp, newValue);
        }
    }

    // application-test.properties: key -> replace
    private void scanByTestKey(String keyApp) {
        if (testProperties.containsKey(keyApp)) {
            this.setProperty(keyApp, testProperties.getProperty(keyApp));
        }
    }

    // ENV: key -> replace
    private boolean scanByKey(String keyApp) {
        String keyEnv = keyApp.replace(".", "_").toUpperCase();
        if (env.containsKey(keyEnv)) {
            this.put(keyApp, env.get(keyEnv));
            return true;
        }
        return false;
    }

    //any runtime
    public final static Path CLASSES_ROOT = Paths.get(URI.create(
            Objects.requireNonNull(
                    ApplicationProperties.class.getResource("/")
            ).toString()));

    //only in Tomcat (not use in tests)
    public final static Path WEB_INF = CLASSES_ROOT.getParent();
}
