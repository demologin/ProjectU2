package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@IntegrationTest
class LogoutServletIT {
    @Mock HttpSession session;
    @Mock HttpServletRequest request;
    @Inject LogoutServlet logoutServlet;

    @Test
    @DisplayName("When get logout then invalidate session")
    void whenGetLogoutThenInvalidateSession() {
        given(request.getSession()).willReturn(session);
        Response actual = logoutServlet.handleGet(request);
        Response expected = Response.redirect(Url.LOGIN);

        assertThat(actual).isEqualTo(expected);
        then(session).should().invalidate();
    }
}
