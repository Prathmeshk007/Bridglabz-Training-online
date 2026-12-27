import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        // Read and validate ages and heights.
        for (int index = 0; index < names.length; index++) {
            do {
                System.out.print("Enter age of " + names[index] + ": ");
                ages[index] = input.nextInt();
            } while (ages[index] < 0);

            do {
                System.out.print("Enter height of " + names[index] + ": ");
                heights[index] = input.nextDouble();
            } while (heights[index] < 0);
        }

        int youngestIndex = 0;
        int tallestIndex = 0;
        for (int index = 1; index < names.length; index++) {
            if (ages[index] < ages[youngestIndex]) {
                youngestIndex = index;
            }
            if (heights[index] > heights[tallestIndex]) {
                tallestIndex = index;
            }
        }

        System.out.println("Youngest friend: " + names[youngestIndex]);
        System.out.println("Tallest friend: " + names[tallestIndex]);
        input.close();
    }
}
