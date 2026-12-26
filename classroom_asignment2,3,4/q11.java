import java.util.Scanner;

public class q11 {
    public static void main(String[] args) {
        // Create a Scanner to read double values.
        Scanner input = new Scanner(System.in);

        // Initialize the total.
        double total = 0.0;

        // Read values until zero or a negative number is entered.
        while (true) {
            double enteredNumber = input.nextDouble();
            if (enteredNumber <= 0) {
                break;
            }
            total += enteredNumber;
        }

        // Display the final total.
        System.out.println("The total is " + total);

        // Close the Scanner.
        input.close();
    }
}
