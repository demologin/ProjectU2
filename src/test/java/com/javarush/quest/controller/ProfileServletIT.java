package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.common.factory.TestDataFixture;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.entity.User;
import com.javarush.quest.entity.UserStats;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;

@IntegrationTest
class ProfileServletIT {
    @Mock HttpServletRequest request;
    @Inject ProfileServlet profileServlet;

    @Test
    @DisplayName("When get profile then render view")
    void whenGetProfileThenRenderView(TestDataFixture fixture) {
        User user = fixture.givenUser();
        given(request.getAttribute(Key.USER)).willReturn(user);

        Response actual = profileServlet.handleGet(request);
        assertThat(actual).isEqualTo(Response.view());

        then(request).should().setAttribute(
                eq(Key.USER_STATS), any(UserStats.class));
    }
}
