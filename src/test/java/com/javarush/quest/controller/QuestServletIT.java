package com.javarush.quest.controller;

import com.javarush.quest.BaseIT;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.exception.impl.EntityNotFoundException;
import com.javarush.quest.repository.GameRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class QuestServletIT extends BaseIT {
    QuestServlet questServlet;
    GameRepository gameRepository;

    @BeforeEach
    void setUp() {
        questServlet = context.getBean(QuestServlet.class);
        gameRepository = context.getBean(GameRepository.class);
        when(request.getAttribute(Key.USER)).thenReturn(testUser);
        when(request.getParameter(Key.ID)).thenReturn("ship");
    }

    @Test
    @DisplayName("When game is present then redirect to scene")
    void whenGameIsPresentThenRedirectToScene() {
        testUser.getGames().add(testGame);
        gameRepository.save(testGame);
        Response expected = Response.redirect(Url.SCENE)
                .withParam(Key.ID, testGame.getCurrentSceneId());
        Response actual = questServlet.handleGet(request);

        assertEquals(expected, actual);
        verify(request, never()).setAttribute(eq(Key.QUEST), any());
    }

    @Test
    @DisplayName("When game not present then render view")
    void whenGameNotPresentThenRenderView() {
        assertEquals(Response.view(), questServlet.handleGet(request));
        verify(request).setAttribute(eq(Key.QUEST), any());
    }

    @Test
    @DisplayName("When quest not found then throw")
    void whenQuestNotFoundThenThrow() {
        when(request.getParameter(Key.ID)).thenReturn("invalid");
        assertThrows(EntityNotFoundException.class, () -> questServlet.handleGet(request));
    }

    @Test
    @DisplayName("When post quest then redirect to start scene")
    void whenPostQuestThenRedirectToStartScene() {
        assertEquals(
                Response.redirect(Url.SCENE).withParam(Key.ID, "ship-0"),
                questServlet.handlePost(request)
        );
    }
}
