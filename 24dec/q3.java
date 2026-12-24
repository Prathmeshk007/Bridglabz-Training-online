public class q3 {
    public static void main(String[] args) {

        int[][] a = {
            {3, 7, 8},
            {9, 11, 18},
            {5, 16, 17}
        };

        for (int i = 0; i < 3; i++) {

            int min = a[i][0];
            int col = 0;

            // Find minimum in each row
            for (int j = 1; j < 3; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            // Check maximum in column
            boolean saddle = true;

            for (int k = 0; k < 3; k++) {
                if (a[k][col] > min) {
                    saddle = false;
                    break;
                }
            }

            if (saddle) {
                System.out.println("Saddle Point: " + min +
                    " at (Row " + (i + 1) +
                    ", Col " + (col + 1) + ")");
            }
        }
    }
}
