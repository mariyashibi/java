import java.util.Scanner;
public class EmployeeMain {
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter number of instructors:");
    int n=sc.nextInt();
    Instructor[] arr=new Instructor[n];
    for(int i=0;i<n;i++)
    {
        System.out.println("\nEnter details of Instructor"+(i+1));
        arr[i]=Instructor.getInput();
    }
    System.out.println("\nInstructor Details:");
    for(Instructor i:arr)
    {
        i.display();
    }
}    
}
