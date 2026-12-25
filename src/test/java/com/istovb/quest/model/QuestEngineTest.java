package com.istovb.quest.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestEngineTest {
    private QuestEngine engine;

    @BeforeEach
    void setUp() {
        engine = new QuestEngine();
    }

    @Test
    void testStartTransitions() {
        assertEquals("win_left", engine.getNextStep("start", "left"));
        assertEquals("lose_right", engine.getNextStep("start", "right"));
        assertEquals("start", engine.getNextStep("start", "unknown"));
    }

    @Test
    void testFinalStates() {
        assertTrue(engine.isFinal("win_left"));
        assertTrue(engine.isFinal("win_right"));
        assertTrue(engine.isFinal("lose_left"));
        assertTrue(engine.isFinal("lose_right"));
        assertFalse(engine.isFinal("start"));
    }

    @Test
    void testWinLose() {
        assertTrue(engine.isWin("win_left"));
        assertTrue(engine.isWin("win_right"));
        assertFalse(engine.isWin("lose_left"));
        assertFalse(engine.isWin("lose_right"));
    }

    @Test
    void testQuestionTexts() {
        String q = engine.getQuestionText("start");
        assertNotNull(q);
        assertTrue(q.contains("развилке"));
    }
}
