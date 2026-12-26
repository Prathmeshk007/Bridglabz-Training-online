import java.util.Scanner;

public class q23 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int counter = 1;

        // Check whether the number is a positive integer.
        if (number > 0) {
            // Iterate using a while loop.
            while (counter <= number) {
                // Print Fizz, Buzz, FizzBuzz, or the number.
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("The number is not a positive integer");
        }

        // Close the Scanner.
        input.close();
    }
}
