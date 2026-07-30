public class Instructor extends Employee {
    String department;
    String subject;
    int instructorid;
    
public Instructor(String name,String gender,int age,int id,double salary,String address,String department, String subject,int instructorid){
        super(name,gender,age,id,salary,address);
        this.department=department;
        this.subject=subject;
        this.instructorid=instructorid;
    }
    public void displayInstructor()
    {
        displayEmployee();
        System.out.println("Department:"+department);
        System.out.println("Subject:"+subject);
        System.out.println("Instructor ID:"+instructorid);
        System.out.println("----------------");


    }
   
    }