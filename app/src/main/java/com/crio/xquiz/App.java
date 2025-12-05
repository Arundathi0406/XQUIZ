
package com.crio.xquiz;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Quiz quiz = new Quiz("General Knowledge Quiz");
        quiz.addQuestion(new Question("What is the capital of France?",
                Arrays.asList("Paris", "Berlin", "Rome", "Madrid"), "Paris"));
        quiz.addQuestion(new Question("What is the capital of Germany?",
                Arrays.asList("Paris", "Berlin", "Rome", "Madrid"), "Berlin"));

        System.out.println("Welcome to the Quiz: " + quiz.getQuizName());
        quiz.attemptQuiz();
        System.out.println("Your Final Score: " + quiz.getFinalScore());
        System.out.println("Answer Key:");
        quiz.revealAnswerKey();
    }
}
