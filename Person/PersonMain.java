import java.util.Scanner;
public class PersonMain {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of instructors:");
        int n=sc.nextInt();
        sc.nextLine();

        Instructor[] instructors=new Instructor[n];
        for(int i=0;i<n;i++)

            {
                System.out.println("Enter details for Instructor:"+(i+1));
                System.out.print("Name:");
                String name=sc.nextLine();
                System.out.print("Gender:");
                String gender=sc.nextLine();
                System.out.print("Age:");
                int age=sc.nextInt();
                System.out.print("Employee ID:");
                int id=sc.nextInt();
                System.out.print("Salary:");
                double salary=sc.nextDouble();
                sc.nextLine();
                System.out.print("Address:");
                String address=sc.nextLine();
                System.out.print("Department:");
                String department=sc.nextLine();
                System.out.print("Subject:");
                String subject=sc.nextLine();
                System.out.print("Insructor ID:");
                int instructorid=sc.nextInt();
                sc.nextLine();

                instructors[i]=new Instructor(name,gender,age,id,salary,address,department,subject,instructorid);
            }
            System.out.println("\n Instructor Details");
            for(Instructor inst: instructors)
            {
                inst.displayInstructor();
            }
            
    }
    
}
