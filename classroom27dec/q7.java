import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int numberOfPersons = input.nextInt();

        if (numberOfPersons <= 0) {
            System.out.println("Invalid number of persons.");
            input.close();
            return;
        }

        double[][] personData = new double[numberOfPersons][3];
        String[] weightStatus = new String[numberOfPersons];

        for (int index = 0; index < numberOfPersons; index++) {
            do {
                System.out.print("Enter weight in kg for person " + (index + 1) + ": ");
                personData[index][0] = input.nextDouble();
            } while (personData[index][0] < 0);

            do {
                System.out.print("Enter height in cm for person " + (index + 1) + ": ");
                personData[index][1] = input.nextDouble();
            } while (personData[index][1] <= 0);

            double heightInMeters = personData[index][1] / 100.0;
            personData[index][2] = personData[index][0]
                    / (heightInMeters * heightInMeters);

            double bmi = personData[index][2];
            if (bmi <= 18.4) {
                weightStatus[index] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatus[index] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatus[index] = "Overweight";
            } else {
                weightStatus[index] = "Obese";
            }
        }

        for (int index = 0; index < numberOfPersons; index++) {
            System.out.println("Person " + (index + 1)
                    + ": Weight=" + personData[index][0] + " kg"
                    + ", Height=" + personData[index][1] + " cm"
                    + ", BMI=" + personData[index][2]
                    + ", Status=" + weightStatus[index]);
        }
        input.close();
    }
}
