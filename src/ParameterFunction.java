public class ParameterFunction {
    public static void calculateTotalMealPrice(double listedPrice,
                                               double tipRate,
                                               double taxRate) { // assign and declare variable in functions argument ()
        double tip = tipRate * listedPrice; // when red variable or its value is not implemented yet in the code
        double tax = taxRate * listedPrice;
        double result = listedPrice + tip + tax;
        System.out.println("your total price is: " + result); // extra space : " does space between
                                                   // variable and string text in console

    }
    public static void main(String[] args) {
        calculateTotalMealPrice(100,.2,.08); // when call function
                                                                      // you have to put in flexible values here
                                                                      // Right order and match the datatype

    }
}
