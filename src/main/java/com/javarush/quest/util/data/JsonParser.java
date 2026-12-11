package com.javarush.quest.util.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javarush.quest.config.annotation.Component;

/**
 * Parses JSON data streams using Jackson's {@code ObjectMapper}.
 */
@Component
public class JsonParser extends JacksonParser {

    public JsonParser() {
        this.mapper = new ObjectMapper();
    }

    @Override
    public boolean canParse(String fileName) {
        return fileName.endsWith(".json");
    }
}
