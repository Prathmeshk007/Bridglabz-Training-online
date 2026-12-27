import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        int maxDigits = 10;
        int[] digits = new int[maxDigits];
        int index = 0;

        // Dynamically expand the array until every digit is stored.
        if (number == 0) {
            digits[index++] = 0;
        } else {
            while (number != 0) {
                if (index == maxDigits) {
                    maxDigits += 10;
                    int[] expandedDigits = new int[maxDigits];
                    for (int copyIndex = 0; copyIndex < digits.length; copyIndex++) {
                        expandedDigits[copyIndex] = digits[copyIndex];
                    }
                    digits = expandedDigits;
                }
                digits[index++] = (int) (number % 10);
                number /= 10;
            }
        }

        int largest = -1;
        int secondLargest = -1;
        for (int digitIndex = 0; digitIndex < index; digitIndex++) {
            int digit = digits[digitIndex];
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
