package com.istovb.quest.model;

import java.util.HashMap;
import java.util.Map;

public class QuestEngine {
    private static final String START = "start";
    private static final String WIN_LEFT = "win_left";
    private static final String WIN_RIGHT = "win_right";
    private static final String LOSE_LEFT = "lose_left";
    private static final String LOSE_RIGHT = "lose_right";

    private final Map<String, QuestionNode> nodes = new HashMap<>();

    public QuestEngine() {
        initTree();
    }

    private void initTree() {
        nodes.put(START, new QuestionNode(
                "Вы стоите на развилке. Куда пойдете?",
                "Налево — к светлой поляне", "Направо — в темную пещеру",
                WIN_LEFT, LOSE_RIGHT));

        nodes.put(WIN_LEFT, new QuestionNode(
                "Вы вышли на светлую поляну. Там сундук с золотом!", null, null, null, null));
        nodes.put(WIN_RIGHT, new QuestionNode(
                "Вы нашли древний артефакт в глубине пещеры!", null, null, null, null));
        nodes.put(LOSE_LEFT, new QuestionNode(
                "Вы попали в болото и увязли. Игра окончена.", null, null, null, null));
        nodes.put(LOSE_RIGHT, new QuestionNode(
                "В пещере вас встретил голодный тролль. Игра окончена.", null, null, null, null));
    }

    public String getNextStep(String currentStep, String answer) {
        QuestionNode node = nodes.get(currentStep);
        if (node == null) return START;
        if ("left".equals(answer)) return node.getLeftNext();
        if ("right".equals(answer)) return node.getRightNext();
        return currentStep;
    }

    public String getQuestionText(String step) {
        return nodes.getOrDefault(step, nodes.get(START)).getText();
    }

    public String getLeftOption(String step) {
        return nodes.getOrDefault(step, nodes.get(START)).getLeftOption();
    }

    public String getRightOption(String step) {
        return nodes.getOrDefault(step, nodes.get(START)).getRightOption();
    }

    public boolean isFinal(String step) {
        return WIN_LEFT.equals(step) || WIN_RIGHT.equals(step) || LOSE_LEFT.equals(step) || LOSE_RIGHT.equals(step);
    }

    public boolean isWin(String step) {
        return WIN_LEFT.equals(step) || WIN_RIGHT.equals(step);
    }

    public String getResultText(String step) {
        return nodes.get(step).getText();
    }
}
