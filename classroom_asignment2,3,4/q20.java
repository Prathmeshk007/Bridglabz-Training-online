import java.util.Scanner;

public class q20 {
    public static void main(String[] args) {
        // Create a Scanner to read salary and years of service.
        Scanner input = new Scanner(System.in);
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        // Calculate a bonus of 5 percent for service above 5 years.
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = salary * 5 / 100;
        }

        // Display the bonus amount.
        System.out.println("The bonus amount is " + bonus);

        // Close the Scanner.
        input.close();
    }
}
