import java.util.Scanner;

public class q31 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int counter = 99;

        // Check whether the number is positive and below 100.
        if (number > 0 && number < 100) {
            // Print multiples using a while loop in reverse order.
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("The number must be positive and less than 100");
        }

        // Close the Scanner.
        input.close();
    }
}
