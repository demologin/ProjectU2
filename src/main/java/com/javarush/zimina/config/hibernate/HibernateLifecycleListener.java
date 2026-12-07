package com.javarush.zimina.config.hibernate;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/** Управляет запуском и остановкой Hibernate в приложении. */
@WebListener
@Slf4j
public class HibernateLifecycleListener implements ServletContextListener {

    private SessionFactory sessionFactory;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        this.sessionFactory = HibernateConfig.createSessionFactory();
        try (Session session = this.sessionFactory.openSession()) {
            Integer result = session.createNativeQuery("SELECT 1", Integer.class)
                    .getSingleResult();
            log.info("Hibernate connection check: {}", result);
       }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (this.sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
