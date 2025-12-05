package com.crio.xquiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quiz {
    private String quizName;
    private List<Question> questions;
    private int finalScore;

    public Quiz(String quizName) {
        if (quizName == null || quizName.isEmpty()) {
            System.out.println("Quiz Name cannot be null or empty!");
        } else {
            this.quizName = quizName;
            this.questions = new ArrayList<>();
            this.finalScore = 0;
        }
    }

    public String getQuizName() {
        return quizName;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public int getFinalScore() {
        return finalScore;
    }

    public void addQuestion(Question question) {
        if (question == null) {
            System.out.println("Question cannot be null!");
        } else {
            questions.add(question);
        }
    }

    public void revealAnswerKey() {
        if (questions.isEmpty()) {
            System.out.println("No questions available to reveal the answer key.");
        } else {
            for (int i = 0; i < questions.size(); i++) {
                System.out.println("Question no. " + (i + 1) + " : " + questions.get(i).getQuestionText() +
                        "\nAnswer no. " + (i + 1) + " : " + questions.get(i).getAnswer());
            }
        }
    }

    public void attemptQuiz() {
        Scanner sc = new Scanner(System.in);
        for (Question question : questions) {
            question.display();
            System.out.print("Your choice: ");
            int choice = sc.nextInt();
            if (choice < 1 || choice > question.getChoices().size()) {
                System.out.println("Invalid choice! Please try again.");
                continue;
            }
            String userAnswer = question.getChoices().get(choice - 1);
            if (question.checkAnswer(userAnswer)) {
                finalScore++;
            }
        }
        sc.close();
    }
}
