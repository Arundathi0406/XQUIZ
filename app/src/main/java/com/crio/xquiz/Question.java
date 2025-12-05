package com.crio.xquiz;


import java.util.List;

public class Question {
    private String questionText;
    private List<String> choices;
    private String answer;

    // Constructor
    public Question(String questionText, List<String> choices, String answer) {
        if (questionText == null || questionText.isEmpty() || 
            choices == null || choices.isEmpty() || answer == null || answer.isEmpty()) {
            throw new IllegalArgumentException("Invalid Question data");
        }

        // Check if the answer exists in the choices list
        if (!choices.contains(answer)) {
            System.out.println("Answer is not present among the choices!");
            return; // Don't initialize the Question object
        }

        // Proceed with initializing the object if everything is valid
        this.questionText = questionText;
        this.choices = choices;
        this.answer = answer;
    }

    // Getter for question text
    public String getQuestionText() {
        return questionText;
    }

    // Getter for choices
    public List<String> getChoices() {
        return choices;
    }

    // Getter for answer
    public String getAnswer() {
        return answer;
    }

    // Method to check answer
    public boolean checkAnswer(String userAnswer) {
        return answer.equals(userAnswer);
    }

    public void display() {}
}
