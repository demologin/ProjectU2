package com.istovb.quest.model;

import java.util.HashMap;
import java.util.Map;

public class QuestEngine {
    public static final String START = "start";
    public static final String BRIDGE = "bridge";
    public static final String FOREST = "forest";
    public static final String SWAMP = "swamp";
    public static final String CAVE = "cave";

    static final String WIN_LEFT = "win_left";
    static final String WIN_RIGHT = "win_right";
    static final String LOSE_LEFT = "lose_left";
    static final String LOSE_RIGHT = "lose_right";

    private final Map<String, QuestionNode> nodes = new HashMap<>();

    public QuestEngine() {
        initTree();
    }

    private void initTree() {

        nodes.put(START, new QuestionNode(
                "Вы стоите на развилке старого леса. Куда пойдете?",
                "Налево — к старому мосту", BRIDGE,
                "Направо — к входу в пещеру", CAVE));

        nodes.put(BRIDGE, new QuestionNode(
                "Мост скрипит под ногами. За ним тропа расходится.",
                "В густой лес", FOREST,
                "По кочкам к болоту", SWAMP));

        nodes.put(FOREST, new QuestionNode(
                "В чаще виднеется свет. Тропа раздваивается.",
                "К светлой поляне", WIN_LEFT,
                "К тёмному входу в пещеру", CAVE));

        nodes.put(SWAMP, new QuestionNode(
                "Тропа ведёт в зловонное болото. Куда свернёте?",
                "Смело шагнуть по кочкам", LOSE_LEFT,
                "Вернуться на развилку", START));

        nodes.put(CAVE, new QuestionNode(
                "В пещере темно и капает вода. Две тропы уходят вглубь.",
                "К блеснувшему в темноте артефакту", WIN_RIGHT,
                "К рёвy из глубины", LOSE_RIGHT));

        nodes.put(WIN_LEFT, new QuestionNode(
                "Вы вышли на светлую поляну. Там сундук с золотом!"));
        nodes.put(WIN_RIGHT, new QuestionNode(
                "Вы нашли древний артефакт в глубине пещеры!"));
        nodes.put(LOSE_LEFT, new QuestionNode(
                "Вы шагнули по кочкам и увязли в болоте. Игра окончена."));
        nodes.put(LOSE_RIGHT, new QuestionNode(
                "В глубине пещеры вас встретил голодный тролль. Игра окончена."));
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
        return WIN_LEFT.equals(step) || WIN_RIGHT.equals(step)
                || LOSE_LEFT.equals(step) || LOSE_RIGHT.equals(step);
    }

    public boolean isWin(String step) {
        return WIN_LEFT.equals(step) || WIN_RIGHT.equals(step);
    }

    public boolean isKnown(String step) {
        return step != null && nodes.containsKey(step);
    }

    public String getResultText(String step) {
        QuestionNode node = nodes.get(step);
        return node != null ? node.getText() : "Результат неизвестен.";
    }
}
