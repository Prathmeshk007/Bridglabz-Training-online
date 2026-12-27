import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        int count = number == 0 ? 1 : 0;
        long temporary = number;
        while (temporary != 0) {
            count++;
            temporary /= 10;
        }

        int[] digits = new int[count];
        int[] frequency = new int[10];

        if (number == 0) {
            digits[0] = 0;
        } else {
            for (int index = 0; index < digits.length; index++) {
                digits[index] = (int) (number % 10);
                number /= 10;
            }
        }

        for (int index = 0; index < digits.length; index++) {
            frequency[digits[index]]++;
        }

        for (int digit = 0; digit < frequency.length; digit++) {
            if (frequency[digit] > 0) {
                System.out.println("Digit " + digit + " occurs "
                        + frequency[digit] + " time(s)");
            }
        }
        input.close();
    }
}
