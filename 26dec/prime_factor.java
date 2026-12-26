class prime_factor {
    public static void main(String[] args) {

        int n = 100;

        System.out.print("Prime Factors: ");

        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                n = n / i;
                i++;
            }
        }
    }
}
