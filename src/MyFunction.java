import java.util.Scanner;

public class MyFunction {
    public static void announceLunchTime() {
        System.out.println("waiting for lunchtime friend");
        System.out.println("print a word when you want to eat your lunch and press enter"
                + ": to start lunchtime");
        Scanner input = new Scanner(System.in);
        input.next(); // assign users input to variable input
        System.out.println("okay it´s time for lunch");
    }

    public static void main(String[] args) {
        announceLunchTime();

    }

}
