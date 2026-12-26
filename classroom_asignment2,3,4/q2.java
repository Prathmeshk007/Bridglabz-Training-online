import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        // Create a Scanner to read the three numbers.
        Scanner input = new Scanner(System.in);

        // Read the three numbers.
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether the first number is the smallest.
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;

        // Display the result.
        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);

        // Close the Scanner.
        input.close();
    }
}
