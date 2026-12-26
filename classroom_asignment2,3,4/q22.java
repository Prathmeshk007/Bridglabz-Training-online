import java.util.Scanner;

public class q22 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Check whether the number is a positive integer.
        if (number > 0) {
            // Iterate through numbers from 1 to the entered number.
            for (int counter = 1; counter <= number; counter++) {
                // Check for multiples of both 3 and 5.
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(counter);
                }
            }
        } else {
            System.out.println("The number is not a positive integer");
        }

        // Close the Scanner.
        input.close();
    }
}
