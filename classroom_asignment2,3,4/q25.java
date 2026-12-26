import java.util.Scanner;

public class q25 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the number is a positive integer.
        if (number > 0) {
            // Find factors using a for loop.
            for (int factor = 1; factor <= number; factor++) {
                if (number % factor == 0) {
                    System.out.println(factor);
                }
            }
        } else {
            System.out.println("The number is not a positive integer");
        }

        // Close the Scanner.
        input.close();
    }
}
