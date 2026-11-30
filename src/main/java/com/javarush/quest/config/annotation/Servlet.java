package com.javarush.quest.config.annotation;

import com.javarush.quest.config.ApplicationContext;
import com.javarush.quest.config.WebConfig;

import java.lang.annotation.*;

/**
 * Marks a class as an HTTP servlet managed by the application's dependency injection container
 * and maps it to a specific URL pattern.
 * <p>
 * This annotation is meta-annotated with {@link Component}, meaning annotated classes are
 * automatically discovered and instantiated with dependency injection by {@link ApplicationContext}.
 * <p>
 * Unlike the standard Jakarta {@code @WebServlet} annotation - which causes the servlet container
 * to instantiate servlets directly via a no-argument constructor - this annotation allows servlets
 * to receive service dependencies through constructor injection before being programmatically
 * registered by {@link WebConfig}.
 */
@Component
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Servlet {

    /**
     * Specifies the URL pattern to which the servlet is mapped.
     *
     * @return the URL pattern string (e.g., {@code "/login"})
     */
    String value();

}
