package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.common.factory.TestDataFixture;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.entity.Quest;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.Collection;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.assertArg;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.eq;

@IntegrationTest
class HomeServletIT {
    @Mock HttpServletRequest request;
    @Inject HomeServlet homeServlet;

    @Test
    @DisplayName("When get home then render view")
    void whenGetHomeThenRenderView(TestDataFixture fixture) {
        Quest quest = fixture.givenQuest();

        Response actual = homeServlet.handleGet(request);
        assertThat(actual).isEqualTo(Response.view());

        then(request).should().setAttribute(eq(Key.QUESTS), assertArg(
                (Collection<Quest> quests) -> assertThat(quests).contains(quest)));
    }
}
