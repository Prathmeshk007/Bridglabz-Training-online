class question2 {
    public static void main(String[] args) {

        int[] a = {4, -15, 6, 9, 7, 11};
        boolean found = false;

        for (int i = 0; i < a.length; i++) {

            if (a[i] < -10) {
                System.out.println("Skipped Glitch: " + a[i]);
                continue;
            }

            if (a[i] > 8) {
                System.out.println("Danger Spike at Reading " + (i + 1));
                System.out.println("Temperature: " + a[i]);
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("All Safe");
        }
    }
}