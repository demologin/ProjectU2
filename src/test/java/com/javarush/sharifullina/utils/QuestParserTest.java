package com.javarush.sharifullina.utils;

import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.exception.CreateGameException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestParserTest {

    private final QuestParser parser = new QuestParser();

    @Test
    void parseShouldReturnQuestWhenTextIsValid() {
        String validText = """
                Название квеста
                ?1 Вопрос первый
                >2 Ответ 1
                >3 Ответ 2
                +2 Победа
                -3 Поражение
                """;

        Quest quest = parser.parse(validText);

        assertNotNull(quest);
        assertEquals("Название квеста", quest.getName());
        assertEquals(3, quest.getQuestions().size());
        assertEquals(2, quest.getAnswers(1L).size());
    }

    @Test
    void parseShouldThrowWhenTextIsNullOrBlank() {
        assertThrows(CreateGameException.class, () -> parser.parse(null));
        assertThrows(CreateGameException.class, () -> parser.parse("   \n  "));
    }

    @Test
    void parseShouldThrowWhenLineHasInvalidSign() {
        String invalidText = """
                Название
                *1 Неверный знак
                """;
        assertThrows(CreateGameException.class, () -> parser.parse(invalidText));
    }

    @Test
    void parseShouldThrowWhenAnswerAppearsBeforeQuestion() {
        String invalidText = """
                Название
                >2 Ответ до вопроса
                """;
        assertThrows(CreateGameException.class, () -> parser.parse(invalidText));
    }

    @Test
    void parseShouldThrowWhenSpaceOrIdIsMissing() {
        assertThrows(CreateGameException.class, () -> parser.parse("Название\n?1БезПробела"));
        assertThrows(CreateGameException.class, () -> parser.parse("Название\n? БезЦифры"));
        assertThrows(CreateGameException.class, () -> parser.parse("Название\n?1 "));
    }
}