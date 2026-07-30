import java.util.Scanner;

public class BillMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Order No: ");
        int orderNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

     
        Product p1 = new Product(101, "A", 2, 25);
        Product p2 = new Product(102, "B", 1, 100);

        double netAmount = p1.total + p2.total;

     
        System.out.println("\n--------------------BILL--------------------");
        System.out.println("Order No : " + orderNo);
        System.out.println("Date     : " + date);
        System.out.println("----------------------------------------------");

        System.out.println("ProductId   Name   Quantity   Unit Price   Total");

System.out.println(p1.productId + "   " +
                   p1.name + "   " +
                   p1.quantity + "   " +
                   p1.unitPrice + "   " +
                   p1.total);

System.out.println(p2.productId + "   " +
                   p2.name + "   " +
                   p2.quantity + "   " +
                   p2.unitPrice + "   " +
                   p2.total);

System.out.println("----------------------------------------------");
System.out.println("Net Amount : " + netAmount);
System.out.println("----------------------------------------------");

sc.close();
    }
}

