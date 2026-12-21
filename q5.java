class q5 {
    public static void main(String[] args) {

        int[] a = {1, 2, 4, 5, 6};
        int sum = 0;

        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }

        int n = a.length + 1;
        int total = n * (n + 1) / 2;

        int missing = total - sum;

        System.out.println("Missing Number: " + missing);
    }
}
