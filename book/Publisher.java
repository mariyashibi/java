import java.util.Scanner;

public class Publisher {
    protected String publisherName;

    public void getPublisher() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Publisher Name: ");
        publisherName = sc.nextLine();
    }

    public void displayPublisher() {
        System.out.println("Publisher Name: " + publisherName);
    }
}