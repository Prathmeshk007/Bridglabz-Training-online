import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        for (int index = 0; index < numbers.length; index++) {
            numbers[index] = input.nextInt();
        }

        for (int index = 0; index < numbers.length; index++) {
            int number = numbers[index];
            if (number > 0) {
                System.out.println(number + " is positive and "
                        + (number % 2 == 0 ? "even" : "odd"));
            } else if (number < 0) {
                System.out.println(number + " is negative");
            } else {
                System.out.println(number + " is zero");
            }
        }

        if (numbers[0] == numbers[numbers.length - 1]) {
            System.out.println("The first and last elements are equal");
        } else if (numbers[0] > numbers[numbers.length - 1]) {
            System.out.println("The first element is greater than the last element");
        } else {
            System.out.println("The first element is less than the last element");
        }
        input.close();
    }
}
