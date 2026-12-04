package com.javarush.quest.controller;

import com.javarush.quest.common.extension.Inject;
import com.javarush.quest.common.extension.IntegrationTest;
import com.javarush.quest.common.factory.TestData;
import com.javarush.quest.common.factory.TestDataFixture;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.entity.Quest;
import com.javarush.quest.entity.Scene;
import com.javarush.quest.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@IntegrationTest
class SceneServletIT {
    @Mock HttpServletRequest request;
    @Inject SceneServlet sceneServlet;

    Scene startScene;
    Scene nextScene;
    Quest quest;

    @BeforeEach
    void setUp(TestDataFixture fixture) {
        startScene = TestData.aScene().build();
        nextScene = TestData.aScene().build();

        quest = fixture.givenQuest(q -> q
                .startSceneId(startScene.getId())
                .scenes(new ArrayList<>(List.of(startScene, nextScene)))
        );
    }

    @Test
    @DisplayName("When get scene then render view")
    void whenGetSceneThenRenderView() {
        given(request.getParameter(Key.ID)).willReturn(startScene.getId());
        Response actual = sceneServlet.handleGet(request);

        assertThat(actual).isEqualTo(Response.view());
        then(request).should().setAttribute(Key.SCENE, startScene);
    }

    @Test
    @DisplayName("When post scene then redirect to next scene")
    void whenPostSceneThenRedirectToNextScene(TestDataFixture fixture) {
        User user = fixture.givenUser();
        fixture.givenGameFor(user, quest);
        given(request.getAttribute(Key.USER)).willReturn(user);
        given(request.getParameter(Key.ID)).willReturn(nextScene.getId());

        Response actual = sceneServlet.handlePost(request);
        Response expected = Response.redirect(Url.SCENE)
                .withParam(Key.ID, nextScene.getId());

        assertThat(actual).isEqualTo(expected);
    }
}
