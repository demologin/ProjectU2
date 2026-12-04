package com.javarush.quest.common.extension;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Composed annotation for running integration tests.
 * <p>
 * Combines {@link MockitoExtension} for Mockito support with {@link ITExtension}
 * for custom DI container management and test data fixture resolution.
 */
@ExtendWith({MockitoExtension.class, ITExtension.class})
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface IntegrationTest {
}
