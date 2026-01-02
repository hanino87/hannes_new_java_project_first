
public class DataTypes { public static void main(String[] args) {
    // here below i declare some datatypes in java
    int myAge= 13;
    double myGrade= 13.5;
    char myFirstChar= 'H';
    boolean hasAComputer= true;
    // all datatypes above is primitive types in Java
    String myName= "Hannes";  // this is a reference data type in Java

    // below im print out this variable in the system

    System.out.println(myAge);
    System.out.println(myGrade);
    System.out.println(myFirstChar);
    System.out.println(hasAComputer);
    System.out.println(myName);

    char myFirstInitial=myName.charAt(0); // grip the first letter in my string variable
    System.out.println(myFirstInitial);
    // this is also an instance method
    // string concatenating

    System.out.println("hello my name is" + " " + myName + " " );



  }
}