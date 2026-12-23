class _4 {
    public static void main(String[] args) {
        int[][] grid = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};
        int n = grid.length;

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {
            primarySum += grid[i][i];
            secondarySum += grid[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal Sum: " + primarySum);
        System.out.println("Secondary Diagonal Sum: " + secondarySum);
    }
}
