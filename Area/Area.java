import java.util.Scanner;

class Area {
    int side, l, b;
    double t, h, r;

    void getInput() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the side of square:");
        side = sc.nextInt();

        System.out.println("Enter the sides of rectangle:");
        l = sc.nextInt();
        b = sc.nextInt();

        System.out.println("Enter sides of triangle:");
        t = sc.nextDouble();
        h = sc.nextDouble();

        System.out.println("Enter radius:");
        r = sc.nextDouble();
    }

    void displayResults() {
        System.out.println("Area of Square: " + area(side));
        System.out.println("Area of Rectangle: " + area(l, b));
        System.out.println("Area of Triangle: " + area(t, h));
        System.out.println("Area of Circle: " + area(r));
    }

  
    int area(int side) {                
        return side * side;
    }

    int area(int l, int b) {              
        return l * b;
    }

    double area(double t, double h) {    
        return 0.5 * t * h;
    }

    double area(double r) {               
        return Math.PI * r * r;
    }
}



