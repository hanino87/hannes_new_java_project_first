
public class Main {
    public static void main(String[] args) {
        Triangle triangleA = new Triangle(15, 8,
                9,10,11);

        System.out.println(triangleA.sideLenThree);
        // call and print out the value of triangleA sideLenThree

        // call the triangle class and do instance triangleA to that class
        double triangleAArea=triangleA.findArea();
        // call method findArea on the instance of the class beacause
        // you need the object to calculate the area. You need the attribute from triangleA
        System.out.println(triangleAArea);
        // call the classinstance beacuse every triangle in the class will have 3 sides
        System.out.println(Triangle.numOfSides);
    }
}