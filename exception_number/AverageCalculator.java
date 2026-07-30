public class AverageCalculator {

    public static double calculateAverage(int[] numbers) throws NegativeNumber {

        int sum = 0;
        int count = 0;

        for (int num : numbers) {

            if (num < 0) {
                throw new NegativeNumber("Negative number entered: " + num);
            }

            sum += num;
            count++;
        }

        return (double) sum / count;
    }
}