import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        int[] digits = new int[10];
        int digitCount = 0;

        if (number == 0) {
            digits[digitCount++] = 0;
        } else {
            while (number != 0) {
                digits[digitCount++] = (int) (number % 10);
                number /= 10;
                if (digitCount == digits.length) {
                    break;
                }
            }
        }

        int largest = -1;
        int secondLargest = -1;
        for (int index = 0; index < digitCount; index++) {
            int digit = digits[index];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }

        if (secondLargest == -1) {
            secondLargest = largest;
        }
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);
        input.close();
    }
}
