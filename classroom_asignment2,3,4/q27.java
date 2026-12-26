import java.util.Scanner;

public class q27 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Initialize the greatest factor beside itself.
        int greatestFactor = 1;

        // Search downward for the first factor.
        if (number > 1) {
            for (int counter = number - 1; counter >= 1; counter--) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
            }
        }

        // Display the greatest factor.
        System.out.println("The greatest factor beside itself is "
                + greatestFactor);

        // Close the Scanner.
        input.close();
    }
}
