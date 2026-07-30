import java.util.Scanner;
public class ExceptionMain {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter username:");
        String username=sc.nextLine();
        System.out.print("Enter password:");
        String password=sc.nextLine();
        try {
            UserAuthentication.check(username, password);
        } catch (MyException e) {
            System.out.println("Exception caught:"+e.getMessage());
        }
        sc.close();
    }
}
