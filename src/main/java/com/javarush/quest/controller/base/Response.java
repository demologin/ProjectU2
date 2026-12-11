package com.javarush.quest.controller.base;

import lombok.NonNull;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.javarush.quest.exception.ErrorMessage.*;

/**
 * Represents the outcome of handling an HTTP request in a servlet, either rendering a JSP view
 * or issuing a redirect.
 */
public sealed interface Response {

    /**
     * Represents a response instructing the servlet to forward to a named JSP view.
     *
     * @param name the logical view name, or an empty string to use the servlet's default view
     */
    record View(@NonNull String name) implements Response {
        private static final View DEFAULT = new View("");
    }

    /**
     * Represents a response instructing the servlet to redirect the client to a target path
     * with optional query parameters.
     *
     * @param target      the target URL path; must not be blank
     * @param queryParams an unmodifiable map of query parameter key-value pairs
     */
    record Redirect(@NonNull String target,
                    @NonNull Map<String, String> queryParams) implements Response {

        /**
         * Validates that the redirect target is non-blank and creates a defensive copy of
         * the query parameters.
         *
         * @throws IllegalArgumentException if {@code target} is blank
         */
        public Redirect {
            if (target.isBlank()) {
                throw new IllegalArgumentException(BLANK_REDIRECT_TARGET);
            }
            queryParams = Map.copyOf(queryParams);
        }

        /**
         * Returns a new {@code Redirect} instance with the specified query parameter added
         * or updated.
         *
         * @param key   the query parameter name; must not be {@code null} or blank
         * @param value the query parameter value; must not be {@code null}
         * @return a new {@code Redirect} containing the appended query parameter
         * @throws IllegalArgumentException if {@code key} is blank
         */
        public Redirect withParam(@NonNull String key,
                                  @NonNull Object value) {
            if (key.isBlank()) {
                throw new IllegalArgumentException(BLANK_QUERY_PARAM_KEY);
            }
            Map<String, String> updatedParams = new LinkedHashMap<>(queryParams);
            updatedParams.put(key, value.toString());
            return new Redirect(target, updatedParams);
        }
    }

    /**
     * Creates a {@link View} response that resolves to the servlet's default JSP view.
     *
     * @return the default {@code View} instance
     */
    static View view() {
        return View.DEFAULT;
    }

    /**
     * Creates a {@link View} response for the specified logical JSP view name.
     *
     * @param name the logical view name; must not be {@code null} or blank
     * @return a {@code View} targeting the given name
     * @throws IllegalArgumentException if {@code name} is blank
     */
    static View view(@NonNull String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(BLANK_VIEW_NAME);
        }
        return new View(name);
    }

    /**
     * Creates a {@link Redirect} response targeting the specified URL path without query parameters.
     *
     * @param target the target URL path; must not be {@code null} or blank
     * @return a {@code Redirect} targeting the specified path
     * @throws IllegalArgumentException if {@code target} is blank
     */
    static Redirect redirect(@NonNull String target) {
        return new Redirect(target, Map.of());
    }
}
