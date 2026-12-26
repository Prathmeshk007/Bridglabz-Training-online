import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        // Create a Scanner to read the integer.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the integer is a positive natural number.
        if (number > 0) {
            // Calculate the factorial using a while loop.
            long factorial = 1;
            int counter = 1;
            while (counter <= number) {
                factorial *= counter;
                counter++;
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
