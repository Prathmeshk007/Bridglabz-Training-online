import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int numberOfPersons = input.nextInt();

        if (numberOfPersons <= 0) {
            System.out.println("Invalid number of persons.");
            input.close();
            return;
        }

        double[] weights = new double[numberOfPersons];
        double[] heights = new double[numberOfPersons];
        double[] bmiValues = new double[numberOfPersons];
        String[] statuses = new String[numberOfPersons];

        for (int index = 0; index < numberOfPersons; index++) {
            do {
                System.out.print("Enter weight in kg for person " + (index + 1) + ": ");
                weights[index] = input.nextDouble();
            } while (weights[index] < 0);

            do {
                System.out.print("Enter height in cm for person " + (index + 1) + ": ");
                heights[index] = input.nextDouble();
            } while (heights[index] <= 0);

            double heightInMeters = heights[index] / 100.0;
            bmiValues[index] = weights[index] / (heightInMeters * heightInMeters);

            if (bmiValues[index] <= 18.4) {
                statuses[index] = "Underweight";
            } else if (bmiValues[index] <= 24.9) {
                statuses[index] = "Normal";
            } else if (bmiValues[index] <= 39.9) {
                statuses[index] = "Overweight";
            } else {
                statuses[index] = "Obese";
            }
        }

        for (int index = 0; index < numberOfPersons; index++) {
            System.out.println("Person " + (index + 1)
                    + ": Height=" + heights[index] + " cm"
                    + ", Weight=" + weights[index] + " kg"
                    + ", BMI=" + bmiValues[index]
                    + ", Status=" + statuses[index]);
        }
        input.close();
    }
}
