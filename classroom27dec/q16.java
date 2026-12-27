import java.util.Scanner;

public class q16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        int index = 0;
        double total = 0.0;

        while (index < numbers.length) {
            double number = input.nextDouble();
            if (number <= 0) {
                break;
            }
            numbers[index] = number;
            index++;
        }

        System.out.print("Numbers: ");
        for (int currentIndex = 0; currentIndex < index; currentIndex++) {
            System.out.print(numbers[currentIndex] + " ");
            total += numbers[currentIndex];
        }
        System.out.println();
        System.out.println("The total value is " + total);
        input.close();
    }
}
