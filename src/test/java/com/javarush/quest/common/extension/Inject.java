package com.javarush.quest.common.extension;

import com.javarush.quest.config.ApplicationContext;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marker annotation for injecting dependencies into test class fields.
 * <p>
 * Processed by {@link ITExtension}, which resolves beans of the matching type
 * from the isolated {@link ApplicationContext} of the current test execution.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Inject {
}
