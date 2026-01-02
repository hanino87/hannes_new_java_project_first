class NestedClassAnswer {

    // Change these boolean values to control whether you see
    // the expected result and/or hints.
    static boolean showExpectedResult = false;
    static boolean showHints = false;

    public class Book {

        private String name; // store the book name

        // Constructor: assign the passed name to the field
        public Book(String name) {
            this.name = name;
        }

        // Method to return the book name
        public String getName() {
            return this.name;
        }
    }

    // Optional: a main method to test your code
    public static void main(String[] args) {
        NestedClassAnswer answer = new NestedClassAnswer();
        Book book = answer.new Book("Best Software Developer Tips");
        System.out.println(book.getName()); // should print: Best Software Developer Tips
    }
}