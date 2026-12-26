import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);

        // Read the number entered by the user.
        int number = input.nextInt();

        // Check whether the number is divisible by 5.
        boolean isDivisibleByFive = number % 5 == 0;

        // Display the result.
        System.out.println("Is the number " + number + " divisible by 5? "
                + isDivisibleByFive);

        // Close the Scanner.
        input.close();
    }
}
