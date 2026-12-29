package com.javarush.sharifullina.utils;

import com.javarush.sharifullina.entity.Answer;
import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.entity.Question;
import com.javarush.sharifullina.entity.Statement;
import com.javarush.sharifullina.exception.CreateGameException;

import java.util.List;
import java.util.Set;

public class QuestParser {

    private static final String QUESTION = "?";
    private static final String ANSWER = ">";
    private static final String LOOSE = "-";
    private static final String WIN = "+";

    private record ParsedLine(String sign, Long id, String text) {}

    public Quest parse(String questText) {
        if (questText == null || questText.isBlank()) {
            throw new CreateGameException("Неправильный формат текста");
        }

        List<String> lines = questText.lines()
                .filter(line -> !line.isBlank())
                .toList();

        if (lines.isEmpty()) {
            throw new CreateGameException("Неправильный формат текста");
        }

        Quest quest = new Quest();
        quest.setName(lines.get(0));

        Long currentQuestionIndex = null;
        for (int i = 1; i < lines.size(); i++) {
            currentQuestionIndex = parseAndAddLine(quest, currentQuestionIndex, lines.get(i));
        }
        return quest;
    }

    private long parseAndAddLine(Quest quest, Long currentQuestionIndex, String line) {
        ParsedLine parsed = splitLine(line, currentQuestionIndex);

        if (parsed.sign().equals(ANSWER)) {
            List<Answer> answers = quest.getAnswers(currentQuestionIndex);
            if (answers == null) {
                throw new CreateGameException("В строке '" + line + "' ответ (>) не может быть добавлен без активного вопроса (?)");
            }
            Answer answer = new Answer();
            answer.setAnswer(parsed.text());
            answer.setNextId(parsed.id());
            quest.getAnswers(currentQuestionIndex).add(answer);
            return currentQuestionIndex;
        }

        Question question = buildQuestion(parsed);
        quest.getQuestions().put(question.getId(), question);
        return parsed.id();
    }

    private Question buildQuestion(ParsedLine parsed) {
        Question question = new Question(parsed.id(), parsed.text());
        Statement statement = switch (parsed.sign()) {
            case LOOSE -> Statement.LOOSE;
            case WIN -> Statement.WIN;
            case QUESTION -> Statement.PLAY;
            default -> throw new IllegalStateException("Неожиданный идентификатор: " + parsed.sign());
        };
        question.setStatement(statement);
        return question;
    }

    private ParsedLine splitLine(String line, Long currentQuestionIndex) {
        String sign = line.substring(0, 1);

        if (isWrongSign(sign)) {
            throw new CreateGameException("В строке '" + line + "' отсутствует идентификатор вначале вопроса/ответа (?>-+)");
        }
        if (currentQuestionIndex == null && !sign.equals(QUESTION)) {
            throw new CreateGameException("В строке '" + line + "' идентификатор должен быть ?");
        }

        int spaceIndex = line.indexOf(" ");

        if (spaceIndex == -1) {
            throw new CreateGameException("В строке '" + line + "' отсутствуют пробелы");
        }
        if (spaceIndex == 1) {
            throw new CreateGameException("В строке '" + line + "' после идентификатора должна идти цифровая метка");
        }

        long idFromText;
        try {
            idFromText = Long.parseLong(line.substring(1, spaceIndex));
        } catch (NumberFormatException e) {
            throw new CreateGameException("В строке '" + line + "' отсутствует цифровая метка или отсутствует пробел после цифровой метки");
        }

        String text = line.substring(spaceIndex + 1);
        if (text.isBlank()) {
            throw new CreateGameException("В строке '" + line + "' отсутствует текст вопроса или ответа");
        }

        return new ParsedLine(sign, idFromText, text);
    }

    private boolean isWrongSign(String sign) {
        return !Set.of(QUESTION, ANSWER, LOOSE, WIN).contains(sign);
    }
}