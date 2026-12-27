import java.util.Scanner;

public class q11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid Number.");
            input.close();
            return;
        }

        int count = number == 0 ? 1 : 0;
        int temporary = number;
        while (temporary > 0) {
            count++;
            temporary /= 10;
        }

        int[] digits = new int[count];
        for (int index = 0; index < digits.length; index++) {
            digits[index] = number % 10;
            number /= 10;
        }

        int sum = 0;
        for (int index = 0; index < digits.length; index++) {
            sum += digits[index];
        }

        System.out.println("Sum of Digits: " + sum);
        input.close();
    }
}
