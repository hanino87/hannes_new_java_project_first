public class Book {

    private String name; // store the book name

    // Constructor: assign the passed name to the field
    public Book(String name) {
        this.name = name;
    }

    // Method to return the book name
    public String getName() {
        return this.name; // call the instance method
    }

    // Main method to test the Book class
    public static void main(String[] args) {
        Book book = new Book("Best Software Developer Tips");
        System.out.println(book.getName()); // prints: Best Software Developer Tips
    }
}


// this is a standalone class book with the main method to print out the bookname that
// is created
