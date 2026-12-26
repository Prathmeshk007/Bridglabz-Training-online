import java.util.Scanner;

public class q24 {
    public static void main(String[] args) {
        // Create a Scanner to read ages and heights.
        Scanner input = new Scanner(System.in);

        // Read Amar's age and height.
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();

        // Read Akbar's age and height.
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();

        // Read Anthony's age and height.
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend.
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("The youngest friend is Amar");
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("The youngest friend is Akbar");
        } else {
            System.out.println("The youngest friend is Anthony");
        }

        // Find the tallest friend.
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("The tallest friend is Amar");
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("The tallest friend is Akbar");
        } else {
            System.out.println("The tallest friend is Anthony");
        }

        // Close the Scanner.
        input.close();
    }
}
