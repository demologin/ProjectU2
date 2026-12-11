package com.javarush.zimina.config.hibernate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {
    private static Configuration createConfiguration(){
        String password = System.getenv("QUEST_DB_PASSWORD");
        Configuration configuration = new Configuration();
        configuration.setProperty("hibernate.connection.password", password);
        return configuration;
    }

    public static SessionFactory createSessionFactory() {
        Configuration configuration = createConfiguration();
        return configuration.buildSessionFactory();
    }
}
