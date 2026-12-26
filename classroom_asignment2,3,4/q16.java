import java.util.Scanner;

public class q16 {
    public static void main(String[] args) {
        // Create a Scanner to read the upper limit.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the input is a natural number.
        if (number > 0) {
            // Iterate from 1 to the entered number.
            for (int counter = 1; counter <= number; counter++) {
                // Display whether the current number is odd or even.
                if (counter % 2 == 0) {
                    System.out.println(counter + " is even");
                } else {
                    System.out.println(counter + " is odd");
                }
            }
        } else {
            // Report an invalid natural number.
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        // Close the Scanner.
        input.close();
    }
}
