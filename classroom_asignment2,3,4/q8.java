import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        // Create a Scanner to read the countdown start value.
        Scanner input = new Scanner(System.in);

        // Read the starting counter value.
        int counter = input.nextInt();

        // Count down to 1 using a while loop.
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close the Scanner.
        input.close();
    }
}
