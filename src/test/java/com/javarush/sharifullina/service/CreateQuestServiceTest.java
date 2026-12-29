package com.javarush.sharifullina.service;

import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.exception.CreateGameException;
import com.javarush.sharifullina.utils.QuestParser;
import com.javarush.sharifullina.utils.QuestValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateQuestServiceTest {

    @Mock
    private QuestParser questParser;

    @Mock
    private QuestValidator questValidator;

    @InjectMocks
    private CreateQuestService createQuestService;

    @Test
    void createQuestShouldParseAndValidateQuest() {
        String rawText = "Текст квеста";
        Quest expectedQuest = new Quest();
        when(questParser.parse(rawText)).thenReturn(expectedQuest);

        Quest actualQuest = createQuestService.createQuest(rawText);

        assertSame(expectedQuest, actualQuest);
        verify(questParser).parse(rawText);
        verify(questValidator).validate(expectedQuest);
    }

    @Test
    void createQuestShouldNotValidateWhenParsingFails() {
        String badText = "Битый текст";
        when(questParser.parse(badText)).thenThrow(new CreateGameException("Ошибка парсинга"));

        assertThrows(CreateGameException.class, () -> createQuestService.createQuest(badText));
        verifyNoInteractions(questValidator);
    }
}
