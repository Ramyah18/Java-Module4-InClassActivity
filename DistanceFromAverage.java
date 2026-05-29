import java.util.Scanner;

public class DistanceFromAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] values = new double[15];
        int count = 0;
        double number;

        System.out.println("Enter up to 15 numbers (99999 to stop):");

        while (count < 15) {
            number = input.nextDouble();

            if (number == 99999) {
                break;
            }

            values[count] = number;
            count++;
        }

        if (count == 0) {
            System.out.println("Error: No values were entered.");
            return;
        }

        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += values[i];
        }

        double average = sum / count;

        System.out.println("Count: " + count);
        System.out.println("Average: " + average);

        System.out.println("Distances from average:");
        for (int i = 0; i < count; i++) {
            double distance = values[i] - average;
            System.out.println(values[i] + " → " + distance);
        }
    }
}