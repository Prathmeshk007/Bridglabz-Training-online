public class question3 {
    public static void main(String[] args) {

        int[][] s = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        // Student averages
        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += s[i][j];
            }

            double avg = sum / 3.0;
            System.out.println("Student Average " + (i + 1) + ": " + avg);
        }

        // Subject averages
        for (int j = 0; j < 3; j++) {
            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += s[i][j];
            }

            double avg = sum / 3.0;
            System.out.println("Subject Average " + (j + 1) + ": " + avg);
        }
    }
}