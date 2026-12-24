public class q6 {
    public static void main(String[] args) {

        int[][] a = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        boolean[] row = new boolean[3];
        boolean[] col = new boolean[3];

        // Step 1: Find original zeros
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        // Step 2: Make rows and columns zero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (row[i] || col[j]) {
                    a[i][j] = 0;
                }
            }
        }

        // Step 3: Print matrix
        for (int i = 0; i < 3; i++) {
            System.out.print("[");

            for (int j = 0; j < 3; j++) {
                System.out.print(a[i][j]);

                if (j < 2) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }
}