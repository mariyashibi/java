import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentMarks sm = new StudentMarks();
        int choice;

        do {
            System.out.println("\n--- MCA Project Marks Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Marks");
            System.out.println("4. Remove Student");
            System.out.println("5. Display All");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    sm.addStudent(roll, marks);
                    break;

                case 2:
                    System.out.print("Enter Roll No: ");
                    sm.searchStudent(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Roll No: ");
                    int r = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    int m = sc.nextInt();
                    sm.updateStudent(r, m);
                    break;

                case 4:
                    System.out.print("Enter Roll No: ");
                    sm.removeStudent(sc.nextInt());
                    break;

                case 5:
                    sm.displayAll();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
