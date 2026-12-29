package com.javarush.sharifullina.entity;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void getImageShouldReturnFormattedImageNameWithId() {
        User user = User.builder().id(12L).build();

        assertEquals("image-12", user.getImage());
    }

    @Test
    void getStatsShouldLazilyInitializeAndReturnSameMap() {
        User user = new User();

        Map<Quest, WinLossCounter> stats1 = user.getStats();
        assertNotNull(stats1);
        assertTrue(stats1.isEmpty());

        Quest quest = new Quest();
        stats1.put(quest, new WinLossCounter(1, 0));

        assertSame(stats1, user.getStats());
        assertEquals(1, user.getStats().size());
    }

    @Test
    void addWinScoreAndAddLossScoreShouldChangeScoreByOne() {
        User user = User.builder().score(10).build();
        Quest quest = new Quest();

        user.finishRound(quest, true);
        assertEquals(11, user.getScore());

        user.finishRound(quest, false);
        assertEquals(10, user.getScore());
    }
    @Test
    void finishRoundShouldUpdateStatsScoreAndRemoveGame() {
        Quest quest = new Quest();
        Game game = new Game(quest);
        User user = User.builder().score(10).build();
        user.getGameMap().put(quest, game);

        user.finishRound(quest, true);

        assertEquals(11, user.getScore());
        assertEquals(1, user.getStats().get(quest).wins());
        assertFalse(user.getGameMap().containsKey(quest));
    }
}
