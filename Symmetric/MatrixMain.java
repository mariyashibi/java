import java.util.Scanner;

public class MatrixMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        System.out.print("Enter columns: ");
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] res = new int[r][c];

        System.out.println("Enter matrix A:");
        MatrixFunctions.read(a, r, c, sc);

        System.out.println("Enter matrix B:");
        MatrixFunctions.read(b, r, c, sc);

        MatrixFunctions.add(a, b, res, r, c);

        System.out.println("Result matrix:");
        MatrixFunctions.display(res, r, c);

        if (MatrixFunctions.isSymmetric(res, r, c)) {
            System.out.println("Result matrix is Symmetric");
        } else {
            System.out.println("Result matrix is NOT Symmetric");
        }

        sc.close();
    }
}