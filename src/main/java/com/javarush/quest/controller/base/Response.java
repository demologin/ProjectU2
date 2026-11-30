package com.javarush.quest.controller.base;

import lombok.NonNull;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.javarush.quest.exception.ErrorMessage.*;

public sealed interface Response {

    record View(@NonNull String name) implements Response {
        private static final View DEFAULT = new View("");
    }

    record Redirect(@NonNull String target,
                    @NonNull Map<String, String> queryParams) implements Response {
        public Redirect {
            if (target.isBlank()) {
                throw new IllegalArgumentException(BLANK_REDIRECT_TARGET);
            }
            queryParams = Map.copyOf(queryParams);
        }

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

    static View view() {
        return View.DEFAULT;
    }

    static View view(@NonNull String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException(BLANK_VIEW_NAME);
        }
        return new View(name);
    }

    static Redirect redirect(@NonNull String target) {
        return new Redirect(target, Map.of());
    }
}
