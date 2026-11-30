package com.javarush.quest.util.data;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * Defines a contract for parsing structured data streams into Java object lists.
 */
public interface DataParser {

    /**
     * Checks whether this parser supports the specified file format based on its name.
     *
     * @param fileName the name or path of the file to inspect
     * @return {@code true} if the file extension is supported by this parser; {@code false} otherwise
     */
    boolean canParse(String fileName);

    /**
     * Parses the input stream content into a list of objects of the specified type.
     *
     * @param <T>         the target element type
     * @param stream      the input stream containing serialized data
     * @param elementType the class representing the target element type
     * @return a list of parsed objects, or an empty list if the stream contains no elements
     * @throws IOException if an I/O error occurs or the stream content cannot be deserialized
     */
    <T> List<T> parseList(InputStream stream, Class<T> elementType) throws IOException;
}
