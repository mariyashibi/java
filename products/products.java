import java.util.Scanner;

class products {
    int pcode;
    String pname;
    int price;


    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Product code : ");
        pcode = sc.nextInt();
        System.out.print("Enter the Product name : ");
        pname = sc.next();
        System.out.print("Enter the Product price : ");
        price = sc.nextInt();
           }

    
    static void display(products p1, products p2, products p3) {
        if (p1.price < p2.price) {
            if (p1.price < p3.price) {
                System.out.println(p1.pname + " has the lowest price");
            } else {
                System.out.println(p3.pname + " has the lowest price");
            }
        } 
        else if (p2.price < p3.price) {
            System.out.println(p2.pname + " has the lowest price");
        } 
        else {
            System.out.println(p3.pname + " has the lowest price");
        }
    }
}
