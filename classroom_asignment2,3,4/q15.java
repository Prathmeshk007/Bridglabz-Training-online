import java.util.Scanner;

public class q15 {
    public static void main(String[] args) {
        // Create a Scanner to read the integer.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the integer is a positive natural number.
        if (number > 0) {
            // Calculate the factorial using a for loop.
            long factorial = 1;
            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            // Print the factorial.
            System.out.println("Factorial of " + number + " is "
                    + factorial);
        } else {
            // Report an invalid value.
            System.out.println("The number " + number
                    + " is not a positive integer");
        }

        // Close the Scanner.
        input.close();
    }
}
