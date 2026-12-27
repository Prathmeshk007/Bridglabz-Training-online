import java.util.Scanner;

public class q17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int[] multiplicationResult = new int[4];

        for (int index = 0; index < multiplicationResult.length; index++) {
            int multiplier = index + 6;
            multiplicationResult[index] = number * multiplier;
        }

        for (int index = 0; index < multiplicationResult.length; index++) {
            int multiplier = index + 6;
            System.out.println(number + " * " + multiplier + " = "
                    + multiplicationResult[index]);
        }
        input.close();
    }
}
