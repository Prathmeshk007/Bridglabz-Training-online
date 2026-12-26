import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        // Create a Scanner to read the number.
        Scanner input = new Scanner(System.in);

        // Read the number.
        int number = input.nextInt();

        // Identify whether the number is positive, negative, or zero.
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        // Close the Scanner.
        input.close();
    }
}
