package com.javarush.sharifullina.utils;

import com.javarush.sharifullina.exception.AppException;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PathHelper {

    public static Path getTextFilesPath() {
        try {
            URL resource = PathHelper.class.getResource("/");
            if (resource == null) {
                throw new IllegalStateException("Корневая директория ресурсов не найдена");
            }
            return Paths.get(resource.toURI())
                    .getParent()
                    .resolve("textfiles");
        } catch (URISyntaxException e) {
            throw new AppException("Ошибка формирования пути к textfiles", e);
        }
    }
}
