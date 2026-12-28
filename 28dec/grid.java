class grid {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        int border = 0, interior = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {

                if (i == 0 || i == 2 || j == 0 || j == 3) {
                    border += arr[i][j];
                } else {
                    interior += arr[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + border);
        System.out.println("Interior Sum: " + interior);
    }
}