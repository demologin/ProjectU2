package com.javarush.quest.config.annotation;

import com.javarush.quest.config.ApplicationContext;

import java.lang.annotation.*;

/**
 * Indicates that an annotated class is a managed component.
 * <p>
 * Classes marked with this annotation are automatically discovered during classpath scanning
 * and instantiated with constructor-based dependency injection by {@link ApplicationContext}.
 */
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Component {

}
