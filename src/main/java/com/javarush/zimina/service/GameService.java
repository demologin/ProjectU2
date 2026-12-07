package com.javarush.zimina.service;

import com.javarush.zimina.entity.Answer;
import com.javarush.zimina.entity.Quest;
import com.javarush.zimina.entity.Question;
import com.javarush.zimina.exception.QuestionNotFoundException;
import com.javarush.zimina.repository.QuestRepository;
import com.javarush.zimina.repository.QuestionRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GameService {
    private final QuestRepository questRepository;
    private final QuestionRepository questionRepository;

    public GameService(QuestRepository questRepository, QuestionRepository questionRepository) {
        this.questRepository = questRepository;
        this.questionRepository = questionRepository;
    }

    public Question start(Long questId) {
        Quest quest = questRepository.findById(questId);
        if (quest == null || quest.getStartQuestionId() == null) {
            log.warn("Cannot start quest {} because it was not found or has no start question", questId);
            return null;
        }
        return questionRepository.findById(quest.getStartQuestionId());
    }

    public Question move(Long currentQuestionId, int answerIndex) {
        Question current = questionRepository.findById(currentQuestionId);
        if (current == null) {
            throw new QuestionNotFoundException("Question with ID " + currentQuestionId + " was not found");
        }
        if ((current.getAnswers().size() <= answerIndex) || (answerIndex < 0)) {
            log.warn("Invalid answer index {} for question {}", answerIndex, currentQuestionId);
            throw new IllegalArgumentException("Invalid answer index: " + answerIndex);
        }
        Answer answer = current.getAnswers().get(answerIndex);
        return questionRepository.findById(answer.getNextQuestionId());
    }

    public Question getQuestion(Long id) {
        return questionRepository.findById(id);
    }
}
