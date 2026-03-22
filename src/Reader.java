public class Reader {
    private String firstName;
    private String lastName;
    private int cardNumber;
    private int borrowedCount;

    public Reader(String firstName, String lastName, int cardNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cardNumber = cardNumber;
        borrowedCount = 0;
    }

    public void printData() {
        System.out.println(firstName + " " + lastName + " " + borrowedCount);
    }

    public void increaseBorrowedCount() {
        borrowedCount = borrowedCount + 1;
    }

    public void decreaseBorrowedCount() {
        borrowedCount = borrowedCount - 1;
    }
}