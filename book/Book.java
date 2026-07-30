import java.util.Scanner;

public class Book extends Publisher {
    protected String bookTitle;
    protected String author;
    protected double price;

    public void getBook() {
        Scanner sc = new Scanner(System.in);
        getPublisher();
        System.out.print("Enter Book Title: ");
        bookTitle = sc.nextLine();
        System.out.print("Enter Author Name: ");
        author = sc.nextLine();
        System.out.print("Enter Price: ");
        price = sc.nextDouble();
    }

    public void displayBook() {
        displayPublisher();
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}