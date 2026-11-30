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

/**
 * Provides a template method foundation for application servlets, handling view rendering
 * and HTTP redirects.
 */
public abstract class BaseServlet extends HttpServlet {
    private final View defaultView;

    /**
     * Initializes the servlet and derives its default JSP view name from the class-level
     * {@link Servlet} annotation.
     *
     * @throws IllegalStateException if the subclass is not annotated with {@link Servlet}
     */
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

    /**
     * Handles HTTP GET requests and returns a {@link Response} describing the view to render
     * or URL to redirect to. Defaults to rendering the servlet's default view.
     *
     * @param request the incoming HTTP servlet request
     * @return a {@link Response} instructing how to complete the request
     */
    protected Response handleGet(HttpServletRequest request) {
        return Response.view();
    }

    /**
     * Handles HTTP POST requests and returns a {@link Redirect} response.
     * Defaults to throwing {@link MethodNotAllowedException} unless overridden by subclasses.
     *
     * @param request the incoming HTTP servlet request
     * @return a {@link Redirect} specifying the post-submission target URL
     * @throws MethodNotAllowedException if HTTP POST is not supported by this servlet
     */
    protected Redirect handlePost(HttpServletRequest request) {
        throw new MethodNotAllowedException(POST_UNSUPPORTED + getClass().getName());
    }

    /**
     * Processes HTTP GET requests by delegating to {@link #handleGet(HttpServletRequest)}
     * and dispatching the resulting response.
     *
     * @param request  the incoming HTTP servlet request
     * @param response the outgoing HTTP servlet response
     * @throws ServletException     if forwarding to a JSP view fails
     * @throws IOException          if an I/O error occurs during view forwarding or redirection
     * @throws NullPointerException if {@link #handleGet(HttpServletRequest)} returns {@code null}
     */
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

    /**
     * Processes HTTP POST requests by delegating to {@link #handlePost(HttpServletRequest)}
     * and sending the resulting redirect.
     *
     * @param request  the incoming HTTP servlet request
     * @param response the outgoing HTTP servlet response
     * @throws IOException          if an I/O error occurs while sending the redirect
     * @throws NullPointerException if {@link #handlePost(HttpServletRequest)} returns {@code null}
     */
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
