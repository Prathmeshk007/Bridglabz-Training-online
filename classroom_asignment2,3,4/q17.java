import java.util.Scanner;

public class q17 {
    public static void main(String[] args) {
        // Create a Scanner to read salary and years of service.
        Scanner input = new Scanner(System.in);

        // Read salary and years of service.
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        // Calculate 5 percent bonus when service is more than 5 years.
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = salary * 5 / 100;
        }

        // Display the bonus amount.
        System.out.println("Bonus amount: " + bonus);

        // Close the Scanner.
        input.close();
    }
}
