public class Employee extends Person {
  int id;
  double salary;
  String address;
    
public Employee(String name,String gender,int age,int id,double salary,String address){
        super(name,gender,age);
        this.id=id;
        this.salary=salary;
        this.address=address;
    }
 public void displayEmployee()
 {
    displayPerson();
    System.out.println("Employee ID:"+id);
    System.out.println("Salary:"+salary);
    System.out.println("Address:"+address);
 }
   
    }



