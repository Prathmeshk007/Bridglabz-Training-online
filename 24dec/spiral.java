public class spiral {
    public static void main(String[] args) {

        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0, bottom = 2;
        int left = 0, right = 2;

        while (top <= bottom && left <= right) {

            // Top row
            for (int i = left; i <= right; i++) {
                System.out.print(a[top][i] + ", ");
            }
            top++;

            // Right column
            for (int i = top; i <= bottom; i++) {
                System.out.print(a[i][right] + ", ");
            }
            right--;

            // Bottom row
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(a[bottom][i] + ", ");
                }
                bottom--;
            }

            // Left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(a[i][left] + ", ");
                }
                left++;
            }
        }
    }
}