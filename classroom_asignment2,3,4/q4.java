import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);

        // Read the number.
        int number = input.nextInt();

        // Check whether the number is a positive natural number.
        if (number > 0) {
            // Calculate the sum using the formula.
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);
        } else {
            // Report that the number is not natural.
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the Scanner.
        input.close();
    }
}
