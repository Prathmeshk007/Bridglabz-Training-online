class question1 {
    public static void main(String[] args) {

        int[] a = {180, 220, 195, 310, 275, 200};

        int sum = 0, max = 0, month = 0;
        int count = 0;

        for (int i = 0; i < 6; i++) {
            sum += a[i];

            if (a[i] > max) {
                max = a[i];
                month = i + 1;
            }
        }

        double avg = sum / 6.0;

        for (int i = 0; i < 6; i++) {
            if (a[i] > avg) {
                count++;
            }
        }

        System.out.printf("Average: %.2f\n", avg);
        System.out.println("Peak Month: " + month);
        System.out.println("Peak Units: " + max);
        System.out.println("Above Average Months: " + count);
    }
}