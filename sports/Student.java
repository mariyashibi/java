import java.util.Scanner;

public class Student {
    int rollNo;
    String name;
    int mark1;
    int mark2;
    int mark3;

    public void getStudentData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Mark 1: ");
        mark1 = sc.nextInt();
        System.out.print("Enter Mark 2: ");
        mark2 = sc.nextInt();
        System.out.print("Enter Mark 3: ");
        mark3 = sc.nextInt();
    }

    public void displayStudentData() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Academic Marks: " + mark1 + ", " + mark2 + ", " + mark3);
    }
}