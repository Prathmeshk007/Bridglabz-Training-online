import java.util.Scanner;

public class q20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        int maxFactors = 10;
        int[] factors = new int[maxFactors];
        int factorIndex = 0;

        for (int value = 1; value <= number; value++) {
            if (number % value == 0) {
                if (factorIndex == maxFactors) {
                    maxFactors *= 2;
                    int[] expandedFactors = new int[maxFactors];
                    for (int index = 0; index < factors.length; index++) {
                        expandedFactors[index] = factors[index];
                    }
                    factors = expandedFactors;
                }
                factors[factorIndex++] = value;
            }
        }

        System.out.print("Factors: ");
        for (int index = 0; index < factorIndex; index++) {
            System.out.print(factors[index] + " ");
        }
        System.out.println();
        input.close();
    }
}
