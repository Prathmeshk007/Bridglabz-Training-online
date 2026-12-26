import java.util.Scanner;

public class q28 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Initialize the greatest factor beside itself.
        int greatestFactor = 1;
        int counter = number - 1;

        // Search downward using a while loop.
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        // Display the greatest factor.
        System.out.println("The greatest factor beside itself is "
                + greatestFactor);

        // Close the Scanner.
        input.close();
    }
}
