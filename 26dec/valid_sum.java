class valid_sum {
    public static void main(String[] args) {

        int[][] a = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };

        int target = a[0][0] + a[0][1] + a[0][2];
        boolean magic = true;

        for (int i = 0; i < 3; i++) {

            int row = 0;
            int col = 0;

            for (int j = 0; j < 3; j++) {
                row += a[i][j];
                col += a[j][i];
            }

            if (row != target || col != target) {
                magic = false;
                break;
            }
        }

        int d1 = a[0][0] + a[1][1] + a[2][2];
        int d2 = a[0][2] + a[1][1] + a[2][0];

        if (d1 != target || d2 != target) {
            magic = false;
        }

        if (magic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }
    }
}