package com.javarush.quest.config.constant;

import lombok.experimental.UtilityClass;

/**
 * Centralizes application-wide constants for request/session attributes, URL routes,
 * and JSP view names.
 */
@UtilityClass
public class Schema {

    /**
     * Defines attribute keys used in HTTP requests, sessions, and JSP templates.
     */
    @UtilityClass
    public class Key {
        public final String ERROR_MESSAGE = "errorMessage";
        public final String ID            = "id";
        public final String LOGIN         = "login";
        public final String PASSWORD      = "password";
        public final String QUEST         = "quest";
        public final String QUESTS        = "quests";
        public final String SCENE         = "scene";
        public final String USER          = "user";
        public final String USER_STATS    = "userStats";
    }

    /**
     * Defines servlet URL mappings and route paths.
     */
    @UtilityClass
    public class Url {
        public final String ROOT     = "";
        public final String HOME     = "/";
        public final String WILDCARD = "/*";

        public final String LOGIN    = "/login";
        public final String LOGOUT   = "/logout";
        public final String PROFILE  = "/profile";
        public final String SCENE    = "/scene";
        public final String SIGNUP   = "/signup";
        public final String QUEST    = "/quest";
    }

    /**
     * Defines JSP template names and path formatting patterns.
     */
    @UtilityClass
    public class Page {
        public final String FORMAT = "/WEB-INF/%s.jsp";

        public final String ERROR  = "error";
        public final String HOME   = "home";
        public final String LOGIN  = "login";
    }
}
