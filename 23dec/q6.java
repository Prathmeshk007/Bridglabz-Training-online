public class q6{
    public static void main(String[] args) {

        int a = 92, b = 88, c = 90;

        double percentage = (a + b + c) / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (a < 40 || b < 40 || c < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && a >= 50 && b >= 50 && c >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.printf("Score: %.2f/10\n", score);
        System.out.println("Standing: " + standing);
    }
}      