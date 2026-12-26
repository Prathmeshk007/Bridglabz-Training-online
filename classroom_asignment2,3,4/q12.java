import java.util.Scanner;

public class q12 {
    public static void main(String[] args) {
        // Create a Scanner to read the natural number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the number is natural.
        if (number > 0) {
            // Calculate the sum using a while loop.
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Calculate the sum using the formula.
            int formulaSum = number * (number + 1) / 2;

            // Compare both computations.
            boolean areResultsCorrect = loopSum == formulaSum;
            System.out.println("Loop sum: " + loopSum);
            System.out.println("Formula sum: " + formulaSum);
            System.out.println("Are both results correct? "
                    + areResultsCorrect);
        } else {
            // Report an invalid natural number.
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the Scanner.
        input.close();
    }
}
