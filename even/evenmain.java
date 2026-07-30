import java.util.Scanner;

public class evenmain{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);        System.out.println("Enter the number:");
        int n=sc.nextInt();
        even e=new even();
        e.evenn(n);
    }
}