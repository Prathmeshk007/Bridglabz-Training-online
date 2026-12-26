import java.util.Scanner;

public class q26 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int factor = 1;

        // Check whether the number is a positive integer.
        if (number > 0) {
            // Find factors using a while loop.
            while (factor <= number) {
                if (number % factor == 0) {
                    System.out.println(factor);
                }
                factor++;
            }
        } else {
            System.out.println("The number is not a positive integer");
        }

        // Close the Scanner.
        input.close();
    }
}
