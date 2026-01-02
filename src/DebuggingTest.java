import java.util.Scanner;

public class DebuggingTest {
        public static void main(String[] args) {

            String WrongAnswer1 = "Ronaldo";
            String WrongAnswer2 = "Pedro";
            String CorrectAnswer = "Hannes";

            // Print initial message
            System.out.println("which player has done most goals in fifa world cup?");
            System.out.println("is it " + WrongAnswer1 + " ? ");
            System.out.println("is it " + WrongAnswer2 + " ? ");
            System.out.println("is it " + CorrectAnswer + " ? ");
            System.out.println("please answer?");
            Scanner input = new Scanner(System.in); // datatype for the user to fill in an answer
            String UserAnswer = input.nextLine();

            if (CorrectAnswer.equals(UserAnswer)) {
                System.out.println("Right answer, " + " " + CorrectAnswer);
            } else {
                System.out.println("Wrong answer! " + "it´s not" + UserAnswer);
            }

        }
}

// whats wrong in the code and how to solve it

// which one is syntax error or which wrong is logical wrong in the coding ?
