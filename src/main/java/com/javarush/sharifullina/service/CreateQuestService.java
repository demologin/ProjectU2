package com.javarush.sharifullina.service;

import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.utils.QuestParser;
import com.javarush.sharifullina.utils.QuestValidator;

public class CreateQuestService {

    private final QuestParser questParser;
    private final QuestValidator questValidator;

    public CreateQuestService(QuestParser questParser, QuestValidator questValidator) {
        this.questParser = questParser;
        this.questValidator = questValidator;
    }


    public Quest createQuest(String questText) {
        Quest quest = questParser.parse(questText);
        questValidator.validate(quest);
        return quest;
    }
}
