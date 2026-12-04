package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.common.factory.TestDataFixture;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@IntegrationTest
class LoginServletIT {
    @Mock HttpSession session;
    @Mock HttpServletRequest request;
    @Inject LoginServlet loginServlet;

    @Test
    @DisplayName("When post login then redirect to home")
    void whenPostLoginThenRedirectToHome(TestDataFixture fixture) {
        User user = fixture.givenUser();
        given(request.getParameter(Key.LOGIN)).willReturn(user.getLogin());
        given(request.getParameter(Key.PASSWORD)).willReturn(user.getPassword());
        given(request.getSession()).willReturn(session);

        Response actual = loginServlet.handlePost(request);
        Response expected = Response.redirect(Url.HOME);

        assertThat(actual).isEqualTo(expected);
        then(session).should().setAttribute(Key.USER, user);
    }
}
