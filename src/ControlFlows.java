import java.util.Scanner;

public class ControlFlows { public static void main(String[] args) {
    // Print initial message
    System.out.println("choose a number between 1-10 please ");
    Scanner input = new Scanner(System.in);
    // assign users number to variable numberInput

    int numberInput = input.nextInt();
    if (numberInput > 5) {
        System.out.println("you will have a good day ");
    } else {
        System.out.println("you will have a bad day ");
    }
 }
}

/// public class Person {
   // String name;  // instansvariablel
   // int age;      // instansvariabel

   // public void sayHello() {
    //    System.out.println(name);
    //}
///}
