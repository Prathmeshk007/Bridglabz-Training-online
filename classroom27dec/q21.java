import java.util.Scanner;

public class q21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid matrix dimensions");
            input.close();
            return;
        }

        int[][] matrix = new int[rows][columns];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = input.nextInt();
            }
        }

        int[] flatArray = new int[rows * columns];
        int flatIndex = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                flatArray[flatIndex++] = matrix[row][column];
            }
        }

        for (int index = 0; index < flatArray.length; index++) {
            System.out.print(flatArray[index] + " ");
        }
        System.out.println();
        input.close();
    }
}
