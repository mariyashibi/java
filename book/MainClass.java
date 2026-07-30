import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Literature");
        System.out.println("2. Fiction");
        System.out.print("Choose Category: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            Literature l = new Literature();
            l.getLiterature();
            l.displayLiterature();
        } else if (choice == 2) {
            Fiction f = new Fiction();
            f.getFiction();
            f.displayFiction();
        } else {
            System.out.println("Invalid Choice");
        }
    }
}