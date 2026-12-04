package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.common.factory.TestData;
import com.javarush.quest.common.factory.TestDataFixture;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.entity.Game;
import com.javarush.quest.entity.Quest;
import com.javarush.quest.entity.User;
import com.javarush.quest.exception.impl.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

@IntegrationTest
class QuestServletIT {
    @Mock HttpServletRequest request;
    @Inject QuestServlet questServlet;

    User user;
    Quest quest;

    @BeforeEach
    void setUp(TestDataFixture fixture) {
        user = fixture.givenUser();
        quest = fixture.givenQuest();
        given(request.getAttribute(Key.USER)).willReturn(user);
        given(request.getParameter(Key.ID)).willReturn(quest.getId());
    }

    @Test
    @DisplayName("When game is present then redirect to scene")
    void whenGameIsPresentThenRedirectToScene(TestDataFixture fixture) {
        Game game = fixture.givenGameFor(user, quest);

        Response actual = questServlet.handleGet(request);
        Response expected = Response.redirect(Url.SCENE)
                .withParam(Key.ID, game.getCurrentSceneId());

        assertThat(actual).isEqualTo(expected);
        then(request).should(never()).setAttribute(eq(Key.QUEST), any());
    }

    @Test
    @DisplayName("When game not present then render view")
    void whenGameNotPresentThenRenderView() {
        Response actual = questServlet.handleGet(request);
        assertThat(actual).isEqualTo(Response.view());
        then(request).should().setAttribute(Key.QUEST, quest);
    }

    @Test
    @DisplayName("When quest not found then throw")
    void whenQuestNotFoundThenThrow() {
        Quest invalidQuest = TestData.aQuest().build();
        given(request.getParameter(Key.ID)).willReturn(invalidQuest.getId());

        Throwable thrown = catchThrowable(() -> questServlet.handleGet(request));
        assertThat(thrown).isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    @DisplayName("When post quest then redirect to start scene")
    void whenPostQuestThenRedirectToStartScene() {
        Response actual = questServlet.handlePost(request);
        Response expected = Response.redirect(Url.SCENE)
                .withParam(Key.ID, quest.getStartSceneId());

        assertThat(actual).isEqualTo(expected);
    }
}
