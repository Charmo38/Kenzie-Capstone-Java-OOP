package com.kenzie.app;// import necessary libraries



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
@JsonIgnoreProperties(ignoreUnknown = true)

public class Application {
    /* Java Fundamentals Capstone project:
       - Define as many variables, properties, and methods as you decide are necessary to
       solve the program requirements.
       - You are not limited to only the class files included here
       - You must write the HTTP GET call inside the CustomHttpClient.sendGET(String URL) method
         definition provided
       - Your program execution must run from the main() method in Main.java
       - The rest is up to you. Good luck and happy coding!
     */

    public boolean isAnswerPlural(String userAnswer, String correctAnswer) {
        userAnswer = userAnswer.trim().toLowerCase();
        correctAnswer = correctAnswer.trim().toLowerCase();

        if (userAnswer.equals(correctAnswer) || (userAnswer + "s").equals(correctAnswer)) {
            return true;
        }
            return false;
    }

    public static void main(String[] args) {

        ArrayList<Integer> usedClues = new ArrayList<>();
        int score = 0;
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        //Makes a List of 10 phrases that get returned if the guess is correct
        ArrayList<String> correctGuesses = new ArrayList<>();
        correctGuesses.add("Congratulations, that's correct!");
        correctGuesses.add("You're absolutely right!");
        correctGuesses.add("Bravo, well done!");
        correctGuesses.add("You've nailed it!");
        correctGuesses.add("Outstanding! You got it!");
        correctGuesses.add("Impressive, that's correct!");
        correctGuesses.add("Right on the money!");
        correctGuesses.add("You're on fire, another correct answer!");
        correctGuesses.add("You're a genius!");
        correctGuesses.add("Perfect, that's the right answer!");

        //Makes a list of 10 phrases that get returned if the guess is incorrect
        ArrayList<String> incorrectGuesses = new ArrayList<>();
        incorrectGuesses.add("That's not the correct response.");
        incorrectGuesses.add("Wrong answer, but you'll get it next time.");
        incorrectGuesses.add("Incorrect, but don't give up.");
        incorrectGuesses.add("Close, but not quite.");
        incorrectGuesses.add("Not quite what we were looking for.");
        incorrectGuesses.add("No, that's not it.");
        incorrectGuesses.add("Sorry, that's the wrong answer.");
        incorrectGuesses.add("Not quite, but keep trying.");
        incorrectGuesses.add("Unfortunately, that's incorrect.");
        incorrectGuesses.add("Oops, that's not quite right.");
        System.out.println();

        // Greeting
        System.out.println("*****  Welcome to the Guessing Game  *****");
        System.out.println("For this Guessing Game, you will go through 10 grueling rounds of Trivia.");
        System.out.println("Each round you will be presented the clues Category, followed by the Question.");
        System.out.println("Every correct guess will award you 1 point!");
        System.out.println("After 10 rounds your final score will be calculated.");
        System.out.println("Do your best and may the odds be ever in your favor!");
        System.out.println();

        //For loop for the 10 rounds of questions
        for (int round = 1; round <= 10; round++) {

            int catIndex, questIndex;
            do {
                catIndex = random.nextInt(100);
                questIndex = catIndex;
            } while (usedClues.contains(questIndex));
            try {
                usedClues.add(questIndex);

                //Request
                String json = CustomHttpClient.sendGET("https://jservice.xyz/api/clues");
                ObjectMapper objectMapper = new ObjectMapper();
                CluesListDTO cluesListDTO = objectMapper.readValue(json, CluesListDTO.class);

                //Presents the request
                System.out.println("Category : " + cluesListDTO.getClues().get(catIndex).getCategory().getTitle());
                System.out.println("Question : " + cluesListDTO.getClues().get(questIndex).getQuestion());
                System.out.println("Please enter an answer : ");
                String answer = scanner.nextLine();
                System.out.println("Your answer is " + answer);


                // if else statement for if user gets correct or incorrect guess
                if (answer.trim().equalsIgnoreCase(cluesListDTO.getClues().get(questIndex).getAnswer().trim())) {
                    System.out.println("Correct!\n");
                    score++;
                    System.out.println();
                } else {
                    int randomInd = random.nextInt(incorrectGuesses.size());
                    System.out.println(incorrectGuesses.get(randomInd) + "\nThe correct answer was " +
                            cluesListDTO.getClues().get(questIndex).getAnswer() + ".");
                    System.out.println();
                }
            } catch (JsonProcessingException e) {
                System.out.println(e.getMessage());
            }
        }
        //ends game and prints final score
        System.out.println("Game Over!");
        System.out.println("Your Score: " + score + "/10");
    }
}