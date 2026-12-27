import java.util.Scanner;

public class q15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int[] multiplicationTable = new int[10];

        for (int index = 0; index < multiplicationTable.length; index++) {
            multiplicationTable[index] = number * (index + 1);
        }

        for (int index = 0; index < multiplicationTable.length; index++) {
            System.out.println(number + " * " + (index + 1) + " = "
                    + multiplicationTable[index]);
        }
        input.close();
    }
}
