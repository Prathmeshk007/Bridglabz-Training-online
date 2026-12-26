import java.util.Scanner;

public class q18 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        // Print the multiplication table from 6 through 9.
        for (int multiplier = 6; multiplier <= 9; multiplier++) {
            int product = number * multiplier;
            System.out.println(number + " * " + multiplier
                    + " = " + product);
        }

        // Close the Scanner.
        input.close();
    }
}
