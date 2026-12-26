import java.util.Scanner;

public class q30 {
    public static void main(String[] args) {
        // Create a Scanner to read the number and power.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int power = input.nextInt();

        // Check whether both values are positive integers.
        if (number > 0 && power > 0) {
            // Initialize the result.
            int result = 1;

            // Multiply the result using a for loop.
            for (int counter = 1; counter <= power; counter++) {
                result *= number;
            }

            // Display the result.
            System.out.println(number + " raised to the power "
                    + power + " is " + result);
        } else {
            System.out.println("Both number and power must be positive integers");
        }

        // Close the Scanner.
        input.close();
    }
}
