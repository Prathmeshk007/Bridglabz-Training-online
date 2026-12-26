import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        // Create a Scanner to read the countdown start value.
        Scanner input = new Scanner(System.in);

        // Read the starting counter value.
        int counter = input.nextInt();

        // Count down to 1 using a for loop.
        for (int current = counter; current >= 1; current--) {
            System.out.println(current);
        }

        // Close the Scanner.
        input.close();
    }
}
