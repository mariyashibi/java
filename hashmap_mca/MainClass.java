import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MCAStudents mca = new MCAStudents();

        int choice;

        do {

            System.out.println("\n---- MCA Student Menu ----");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Rank: ");
                    int rank = sc.nextInt();

                    mca.addStudent(name, age, rank);
                    break;

                case 2:
                    System.out.print("Enter Admission No: ");
                    String search = sc.next();
                    mca.searchStudent(search);
                    break;

                case 3:
                    System.out.print("Enter Admission No: ");
                    String remove = sc.next();
                    mca.removeStudent(remove);
                    break;

                case 4:
                    mca.displayAll();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}