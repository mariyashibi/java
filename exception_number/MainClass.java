import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of integers: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {

            try {
                System.out.print("Enter number: ");
                numbers[i] = sc.nextInt();

                if (numbers[i] < 0) {
                    throw new NegativeNumber("Negative numbers are not allowed");
                }

            } catch (NegativeNumber e) {
                System.out.println("Exception: " + e.getMessage());
                i--; 
            }
        }

        try {
            double avg = AverageCalculator.calculateAverage(numbers);
            System.out.println("Average = " + avg);

        } catch (NegativeNumber e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}