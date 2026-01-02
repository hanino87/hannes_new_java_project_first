public class ReturnTypeFunction {
    public static double calculateTotalMealPrice(double listedPrice, // take away void and choose datatype to return
                                               double tipRate,
                                               double taxRate) { // assign and declare variable in functions argument ()
        double tip = tipRate * listedPrice; // when red variable or its value is not implemented yet in the code
        double tax = taxRate * listedPrice;
        double result;
        result = listedPrice + tip + tax;
        return result; // variable for return the value from function

    }
    public static void main(String[] args) {
        double groupTotalMealPrice =calculateTotalMealPrice(100,.2,.08); //
        System.out.println(groupTotalMealPrice);
        // assign the return value to a variable and its value to the function
        // then print out the return value
        System.out.println("here comes how much each person paid for the meal ");

        double individuaTotalMealCoast=groupTotalMealPrice/5; // assign individual
        System.out.println("every individual paid" + " " + individuaTotalMealCoast + " " + "pound");
    }
}
