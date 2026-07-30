import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N (number of Strings): ");
        int n = sc.nextInt();
        String[] strArray = new String[n];
        for (int i = 0; i < n; i++) {
            strArray[i] = sc.next();
        }
        GbubbleSort<String> stringSorter = new GbubbleSort<>(strArray);
        stringSorter.sort();
        System.out.print("Sorted: ");
        stringSorter.display();

        System.out.print("\nEnter M (number of Integers): ");
        int m = sc.nextInt();
        Integer[] intArray = new Integer[m];
        for (int i = 0; i < m; i++) {
            intArray[i] = sc.nextInt();
        }
        GbubbleSort<Integer> intSorter = new GbubbleSort<>(intArray);
        intSorter.sort();
        System.out.print("Sorted: ");
        intSorter.display();

        sc.close();
    }
}