import java.util.Scanner;
public class Instructor extends Employee {
    private String department;
    private String subject;

    public Instructor(int id,String name,double salary,String address,String department,String subject){
        super(id,name,salary,address);
        this.department=department;
        this.subject=subject;
    }
    public void display()
    {
        System.out.println("ID:"+id);
        System.out.println("Name:"+name);
        System.out.println("Salary:"+salary);
        System.out.println("Address:"+address);
        System.out.println("Department:"+department);
        System.out.println("Subject:"+subject);
        System.out.println("---------------");
    }
    public static Instructor getInput()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("ID:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.print("Name:");
        String name=sc.nextLine();
        System.out.print("Salary:");
        double salary=sc.nextDouble();
        sc.nextLine();
        System.out.print("Address:");
        String address =sc.nextLine();
        System.out.print("Department:");
        String department=sc.nextLine();
        System.out.print("Subject:");
        String subject=sc.nextLine();
        
        return new Instructor(id, name, salary, address, department, subject);
        

    }
}
