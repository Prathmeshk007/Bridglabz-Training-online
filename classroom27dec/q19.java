import java.util.Scanner;

public class q19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid natural number");
            input.close();
            return;
        }

        int[] evenNumbers = new int[number / 2 + 1];
        int[] oddNumbers = new int[number / 2 + 1];
        int evenIndex = 0;
        int oddIndex = 0;

        for (int value = 1; value <= number; value++) {
            if (value % 2 == 0) {
                evenNumbers[evenIndex++] = value;
            } else {
                oddNumbers[oddIndex++] = value;
            }
        }

        System.out.print("Even numbers: ");
        for (int index = 0; index < evenIndex; index++) {
            System.out.print(evenNumbers[index] + " ");
        }
        System.out.println();

        System.out.print("Odd numbers: ");
        for (int index = 0; index < oddIndex; index++) {
            System.out.print(oddNumbers[index] + " ");
        }
        System.out.println();
        input.close();
    }
}
