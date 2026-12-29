package com.javarush.sharifullina.controller;

import com.javarush.sharifullina.cmd.Command;
import com.javarush.sharifullina.cmd.Home;
import com.javarush.sharifullina.config.Winter;
import com.javarush.sharifullina.exception.AppException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
public class HttpResolver {

    public Command resolve(HttpServletRequest req) {
        String path = extractCommandPath(req);
        String simpleName = convertKebabToPascalCase(path);
        if (simpleName.isEmpty()) {
            throw new AppException("Некорректный URI запроса: " + req.getRequestURI());
        }

        String className = Command.class.getPackageName() + "." + simpleName;
        try {
            Class<?> clazz = Class.forName(className);
            return (Command) Winter.getBean(clazz);
        } catch (ClassNotFoundException e) {
            log.warn("Команда не найдена для пути: {}, переход на Home", path, e);
            return Winter.getBean(Home.class);
        }
    }

    private String extractCommandPath(HttpServletRequest req) {
        String uri = req.getRequestURI();
        if (uri == null || uri.isBlank()) {
            return "home";
        }

        String contextPath = req.getContextPath();
        if (contextPath != null && !contextPath.isEmpty() && uri.startsWith(contextPath)) {
            uri = uri.substring(contextPath.length());
        }

        int queryIndex = uri.indexOf('?');
        if (queryIndex >= 0) {
            uri = uri.substring(0, queryIndex);
        }

        String[] segments = uri.split("/");
        for (String segment : segments) {
            if (!segment.isBlank()) {
                return segment;
            }
        }
        return "home";
    }

    private String convertKebabToPascalCase(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        return Arrays.stream(input.split("-"))
                .filter(part -> !part.isBlank())
                .map(part -> Character.toUpperCase(part.charAt(0)) + part.substring(1).toLowerCase())
                .collect(Collectors.joining());
    }
}
