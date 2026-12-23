class _6 {
    public static void main(String[] args) {
        int rows = 4;

        for (int r = 1; r <= rows; r++) {
            for (int i = rows - r; i > 0; i--) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * r - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
