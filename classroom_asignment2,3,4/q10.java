import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        // Create a Scanner to read double values.
        Scanner input = new Scanner(System.in);

        // Initialize the total and read the first value.
        double total = 0.0;
        double enteredNumber = input.nextDouble();

        // Continue until the user enters zero.
        while (enteredNumber != 0) {
            total += enteredNumber;
            enteredNumber = input.nextDouble();
        }

        // Display the final total.
        System.out.println("The total is " + total);

        // Close the Scanner.
        input.close();
    }
}
