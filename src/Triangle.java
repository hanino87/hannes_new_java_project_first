public class Triangle {
    static int numOfSides=3; // class variable beacuse every triangle has 3 sides will not change per instance
    double base; // instance variable every triangle have different base value
    double height;
    double sideLenOne;
    double sideLenTwo;
    double sideLenThree;

    // this is the constructor of the class triangle in java
    public Triangle (double base, double height,
                     double sideLenOne, double sideLenTwo,
                     double sideLenThree){
        this.base=base; // using this keyword and dot
        this.height=height;
        this.sideLenOne=sideLenOne;
        this.sideLenTwo=sideLenTwo;
        this.sideLenThree=sideLenThree;
    }
    public double findArea() {// create a method findArea to use two instance variables to calculate area of triangle
            return (this.base * this.height)/2; // here you call the instance variable with . and this
    } // metod to calculate are of the triangle findArea the class Triangle
}
