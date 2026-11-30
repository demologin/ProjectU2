package com.javarush.quest.config;

import com.javarush.quest.config.annotation.Component;
import com.javarush.quest.config.annotation.Servlet;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class WebConfig {

    public void registerServlets(ServletContext servletContext,
                                 ApplicationContext applicationContext) {
        Map<Class<?>, Object> beans = applicationContext.getBeans();

        beans.forEach((type, bean) -> {
            if (!HttpServlet.class.isAssignableFrom(type)) return;

            Servlet annotation = type.getAnnotation(Servlet.class);
            if (annotation == null) return;

            servletContext
                    .addServlet(type.getSimpleName(), (HttpServlet) bean)
                    .addMapping(annotation.value());
        });
    }
}
