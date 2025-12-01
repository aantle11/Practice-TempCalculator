import java.util.Scanner;

public class TempCalc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of days: ");
        int n = scanner.nextInt();

        double[] temperatures = new double[n];

        System.out.println("Enter the temperatures:");
        for (int i = 0; i < n; i++) {
            temperatures[i] = scanner.nextDouble();
        }

        double sum = 0;
        for (double temp : temperatures) {
            sum += temp;
        }
        double average = sum / n;
        System.out.println("Average temperature: " + average);

        int countAboveAverage = 0;
        for (double temp : temperatures) {
            if (temp > average) {
                countAboveAverage++;
            }
        }
        System.out.println("Number of days above average: " + countAboveAverage);
    }
}