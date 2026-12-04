package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.common.factory.TestData;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.controller.base.Response.Redirect;
import com.javarush.quest.entity.User;
import com.javarush.quest.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;

@IntegrationTest
class SignupServletIT {
    @Mock HttpSession session;
    @Mock HttpServletRequest request;
    @Inject SignupServlet signupServlet;
    @Inject UserRepository userRepository;

    User user;

    @BeforeEach
    void setUp() {
        user = TestData.aUser().build();
        given(request.getParameter(Key.LOGIN)).willReturn(user.getLogin());
        given(request.getParameter(Key.PASSWORD)).willReturn(user.getPassword());
        given(request.getSession()).willReturn(session);
    }

    @Test
    @DisplayName("When post signup then redirect to profile")
    void whenPostSignupThenRedirectToProfile() {
        String actual = signupServlet.handlePost(request).target();
        String expected = Response.redirect(Url.PROFILE).target();

        assertThat(actual).isEqualTo(expected);
        then(session).should().setAttribute(eq(Key.USER), any(User.class));
    }

    @Test
    @DisplayName("When post signup then create new user")
    void whenPostSignupThenCreateNewUser() {
        Redirect actual = signupServlet.handlePost(request);
        Optional<User> createdUser = userRepository.findFirstBy(
                user.getLogin(), user.getPassword());

        assertThat(createdUser).isPresent();
        assertThat(actual.queryParams()).containsKey(Key.ID);
    }
}
