import java.util.Scanner;

public class q29 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the number is positive and below 100.
        if (number > 0 && number < 100) {
            // Print multiples of the number below 100 in reverse order.
            for (int counter = 99; counter >= 1; counter--) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
            }
        } else {
            System.out.println("The number must be positive and less than 100");
        }

        // Close the Scanner.
        input.close();
    }
}
