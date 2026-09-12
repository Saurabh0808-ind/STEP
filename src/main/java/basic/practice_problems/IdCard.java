package basic.practice_problems;

public class IdCard {

    String name;
    int booksIssued;

    // Constructor
    IdCard(String name, int booksIssued) {
        this.name = name;
        this.booksIssued = booksIssued;
    }

    public static void main(String[] args) {

        // Create Ravi's ID card
        IdCard ravi = new IdCard("Ravi", 0);

        // Both variables point to the same object
        IdCard duplicate = ravi;

        // Change through duplicate reference
        duplicate.booksIssued = 3;

        // Create a separate object
        IdCard separate = new IdCard("Ravi", 3);

        System.out.println(
                "Ravi's booksIssued (via first variable): "
                        + ravi.booksIssued
        );

        System.out.println(
                "duplicate == ravi: " +
                        (duplicate == ravi)
        );

        System.out.println(
                "separate == ravi: " +
                        (separate == ravi)
        );
    }

}
