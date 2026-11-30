package com.javarush.quest.util;

import com.javarush.quest.config.annotation.Component;
import com.javarush.quest.util.data.DataParser;
import com.javarush.quest.util.data.JsonParser;
import com.javarush.quest.util.data.YamlParser;
import lombok.NonNull;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static com.javarush.quest.exception.ErrorMessage.*;

/**
 * Loads and deserializes classpath resources into domain objects using registered parsers.
 */
@Component
public class ResourceLoader {
    private final List<DataParser> parsers = new ArrayList<>();

    public ResourceLoader(JsonParser jsonParser, YamlParser yamlParser) {
        parsers.add(jsonParser);
        parsers.add(yamlParser);
    }

    /**
     * Loads a classpath resource and deserializes its contents into a list of objects.
     *
     * @param <T>         the target element type
     * @param resource    the classpath-relative path to the resource file; must not be {@code null}
     * @param elementType the class representing the target element type
     * @return a list of deserialized objects, or an empty list if the resource contains no entries
     * @throws IllegalArgumentException if no registered parser supports the resource file extension
     * @throws RuntimeException         if an I/O error occurs while reading or parsing the resource
     */
    public <T> List<T> loadList(@NonNull String resource, Class<T> elementType) {
        DataParser parser = findParser(resource);

        try (InputStream stream = mapResourceToStream(resource)) {
            return parser.parseList(stream, elementType);
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    private DataParser findParser(String resource) {
        return parsers.stream()
                .filter(parser -> parser.canParse(resource))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(UNSUPPORTED_FILE + resource));
    }

    private InputStream mapResourceToStream(String resource) {
        return getClass().getClassLoader().getResourceAsStream(resource);
    }
}
