package com.javarush.quest.controller.base;

import com.javarush.quest.config.annotation.Servlet;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response.Redirect;
import com.javarush.quest.controller.base.Response.View;
import com.javarush.quest.exception.impl.MethodNotAllowedException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.javarush.quest.exception.ErrorMessage.*;

public abstract class BaseServlet extends HttpServlet {
    private final View defaultView;

    protected BaseServlet() {
        Servlet annotation = getClass().getAnnotation(Servlet.class);

        if (annotation == null) {
            throw new IllegalStateException(ANNOTATION_REQUIRED + getClass().getName());
        }
        String name = extractViewName(annotation.value());
        defaultView = Response.view(name);
    }

    private static String extractViewName(String urlPattern) {
        String path = urlPattern.endsWith("/*")
                ? urlPattern.substring(0, urlPattern.length() - 2)
                : urlPattern;

        int lastSlash = path.lastIndexOf('/');
        String name = (lastSlash >= 0) ? path.substring(lastSlash + 1) : path;
        return name.isBlank() ? Page.HOME : name;
    }

    protected Response handleGet(HttpServletRequest request) {
        return Response.view();
    }

    protected Redirect handlePost(HttpServletRequest request) {
        throw new MethodNotAllowedException(POST_UNSUPPORTED + getClass().getName());
    }

    @Override
    protected final void doGet(HttpServletRequest request,
                               HttpServletResponse response
    ) throws ServletException, IOException {
        switch (handleGet(request)) {
            case View view -> renderView(view, request, response);
            case Redirect redirect -> sendRedirect(redirect, request, response);
            case null -> throw new NullPointerException(NULL_RESPONSE);
        }
    }

    @Override
    protected final void doPost(HttpServletRequest request,
                                HttpServletResponse response
    ) throws IOException {
        Redirect redirect = handlePost(request);
        Objects.requireNonNull(redirect, NULL_RESPONSE);
        sendRedirect(redirect, request, response);
    }

    private void renderView(View view,
                            HttpServletRequest request,
                            HttpServletResponse response
    ) throws ServletException, IOException {
        View renderedView = view.name().isBlank() ? defaultView : view;
        String viewPath = String.format(Page.FORMAT, renderedView.name());
        request.getRequestDispatcher(viewPath).forward(request, response);
    }

    private void sendRedirect(Redirect redirect,
                              HttpServletRequest request,
                              HttpServletResponse response
    ) throws IOException {
        String target = redirect.target();
        String path = target.startsWith("/") ? target : "/" + target;
        String query = buildQueryString(redirect.queryParams());
        response.sendRedirect(request.getContextPath() + path + query);
    }

    private static String buildQueryString(Map<String, String> queryParams) {
        if (queryParams.isEmpty()) return "";

        return queryParams.entrySet().stream()
                .map(param -> {
                    String key = encode(param.getKey());
                    String value = encode(param.getValue());
                    return "%s=%s".formatted(key, value);
                })
                .collect(Collectors.joining("&", "?", ""));
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
