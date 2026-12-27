import java.util.Scanner;

public class q5 {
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
        if (number == 0) {
            digits[0] = 0;
        } else {
            for (int index = 0; index < digits.length; index++) {
                digits[index] = (int) (number % 10);
                number /= 10;
            }
        }

        int[] reversedDigits = new int[digits.length];
        for (int index = 0; index < digits.length; index++) {
            reversedDigits[index] = digits[digits.length - 1 - index];
        }

        System.out.print("Reversed number: ");
        for (int index = 0; index < reversedDigits.length; index++) {
            System.out.print(reversedDigits[index]);
        }
        System.out.println();
        input.close();
    }
}
