package com.javarush.quest.common.extension;

import com.javarush.quest.common.factory.TestDataFixture;
import com.javarush.quest.config.ApplicationContext;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolver;
import org.junit.jupiter.api.extension.TestInstancePostProcessor;

import java.lang.reflect.Field;

/**
 * JUnit 5 extension that manages the lifecycle of {@link ApplicationContext}
 * for integration tests.
 * <p>
 * Lazily instantiates a fresh context per test method via {@link ExtensionContext.Store},
 * ensuring complete isolation of in-memory repositories between tests. Injects beans into fields
 * annotated with {@link Inject} and resolves {@link TestDataFixture} as a parameter for test
 * and lifecycle methods.
 */
public class ITExtension implements ParameterResolver, TestInstancePostProcessor {
    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(ITExtension.class);

    private ApplicationContext getApplicationContext(ExtensionContext extensionContext) {
        return extensionContext
                .getStore(NAMESPACE)
                .getOrComputeIfAbsent(
                        "applicationContext",
                        key -> new ApplicationContext(),
                        ApplicationContext.class
                );
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext,
                                     ExtensionContext extensionContext) {
        return TestDataFixture.class == parameterContext.getParameter().getType();
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext,
                                   ExtensionContext extensionContext) {
        return new TestDataFixture(getApplicationContext(extensionContext));
    }

    @Override
    public void postProcessTestInstance(Object testInstance,
                                        ExtensionContext extensionContext) throws Exception {
        ApplicationContext appContext = getApplicationContext(extensionContext);

        for (Field field : testInstance.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Inject.class)) {
                field.setAccessible(true);
                Object bean = appContext.getBean(field.getType());
                field.set(testInstance, bean);
            }
        }
    }
}
