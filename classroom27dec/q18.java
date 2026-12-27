import java.util.Scanner;

public class q18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] heights = new double[11];
        double totalHeight = 0.0;

        for (int index = 0; index < heights.length; index++) {
            heights[index] = input.nextDouble();
            totalHeight += heights[index];
        }

        double meanHeight = totalHeight / heights.length;
        System.out.println("Mean height: " + meanHeight);
        input.close();
    }
}
