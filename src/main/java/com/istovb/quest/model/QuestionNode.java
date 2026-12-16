package com.istovb.quest.model;

public class QuestionNode {
    private final String text;
    private final String leftOption;
    private final String rightOption;
    private final String leftNext;
    private final String rightNext;

    public QuestionNode(String text, String leftOption, String rightOption, String leftNext, String rightNext) {
        this.text = text;
        this.leftOption = leftOption;
        this.rightOption = rightOption;
        this.leftNext = leftNext;
        this.rightNext = rightNext;
    }

    public String getText() { return text; }
    public String getLeftOption() { return leftOption; }
    public String getRightOption() { return rightOption; }
    public String getLeftNext() { return leftNext; }
    public String getRightNext() { return rightNext; }
}
