public class Main {
    public static void main(String[] args) {

        Library lib = new Library(10);

        Book b1 = new Book("Java", "Sviatoslav", 200, true);
        Book b2 = new Book("Python", "Sviatoslav", 540, true);
        Book b3 = new Book("C++", "Sviatoslav", 300, true);

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        Reader r1 = new Reader("Sviatoslav", "Test", 1);

        lib.printAvailableBooks();

        lib.borrowBook("Java", r1);

        System.out.println("after borrow");
        lib.printAvailableBooks();

        lib.returnBook("Java", r1);

        System.out.println("after return");
        lib.printAvailableBooks();
    }
}