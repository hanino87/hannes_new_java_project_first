import java.util.Scanner;

public class InputExample {
    public static void main(String[] args) {

        String myName = "Hannes";
        int myAGE = 37;

        // Print initial message
        System.out.println(myName + " your age is now " + myAGE);

        Scanner input = new Scanner(System.in);

        // Ask user for updated age
        System.out.print("What is your age now when you had your birthday? ");
        myAGE = input.nextInt();

        // Print updated age
        System.out.println("Hello, your age is now " + myAGE + " " + myName);
    }
}
