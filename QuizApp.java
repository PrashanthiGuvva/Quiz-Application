package in.puppy;
import java.util.Scanner;
public class QuizApp {
        public static void main(String[] args) {
            String[] questions = {
                    "1. Is java interpretable or compiled?",
                    "2. Which loop executes at least once?",
                    "3. what is the keyword to implement interface'?",
                    "4. which polymorphism can be achieved through overriding?",
                    "5. how many types of arrays are there?"
            };
            String[][] options = {
                    {"A. interpreted", "B. Compiled", "C. Both", "D. None"},
                    {"A. Do-While", "B. While", "C. For", "D. None"},
                    {"A. Extends", "B. Implements", "C. Follows", "D. None"},
                    {"A. Run time", "B. Compile time", "C. both", "D. None"},
                    {"A. 1", "B. 2", "C. 3", "D. 4"}
            };

            // Correct answers
            char[] answers = {'C', 'A', 'B', 'A', 'B'};

            // To store user's answers
            char[] userAnswers = new char[questions.length];

            int score = 0;
            Scanner input = new Scanner(System.in);

            // Quiz starts
            for (int i = 0; i < questions.length; i++) {
                System.out.println(questions[i]);
                for (String option : options[i]) {
                    System.out.println(option);
                }

                System.out.print("Your answer (A/B/C/D): ");
                userAnswers[i] = Character.toUpperCase(input.next().charAt(0));

                if (userAnswers[i] == answers[i]) {
                    score++;
                }
                System.out.println(); // line break
            }

            // Quiz result
            System.out.println("Quiz Over!");
            System.out.println("You scored: " + score + "/" + questions.length);
            input.close();
        }
    }

