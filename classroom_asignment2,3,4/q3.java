import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        // Create a Scanner to read the three numbers.
        Scanner input = new Scanner(System.in);

        // Read the three numbers.
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether each number is the largest.
        boolean isFirstLargest = number1 >= number2 && number1 >= number3;
        boolean isSecondLargest = number2 >= number1 && number2 >= number3;
        boolean isThirdLargest = number3 >= number1 && number3 >= number2;

        // Display the result for each number.
        System.out.println("Is the first number the largest? "
                + isFirstLargest);
        System.out.println("Is the second number the largest? "
                + isSecondLargest);
        System.out.println("Is the third number the largest? "
                + isThirdLargest);

        // Close the Scanner.
        input.close();
    }
}
