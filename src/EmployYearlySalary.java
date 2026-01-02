
public class EmployYearlySalary {
    public static double calculateEmployYearlySalary(double hoursPerWeek,
                                               double amountPerHour
                                               ) { // assign and declare variable in functions argument ()
        return hoursPerWeek * amountPerHour *52;

        // implement if statement that return 0 if you have worked 0 hours and 0 weeks

    }
    public static void main(String[] args) {
        double employTotalYearlySalary= calculateEmployYearlySalary(40,12.5);
        System.out.println("Hello, here is your total yearly salary " + " " + employTotalYearlySalary);


    }
}