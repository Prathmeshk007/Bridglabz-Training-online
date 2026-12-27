import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }

        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];

        for (int index = 0; index < numberOfStudents; index++) {
            double physics;
            double chemistry;
            double maths;

            do {
                System.out.print("Enter Physics, Chemistry and Maths marks for student "
                        + (index + 1) + ": ");
                physics = input.nextDouble();
                chemistry = input.nextDouble();
                maths = input.nextDouble();
                if (physics < 0 || chemistry < 0 || maths < 0
                        || physics > 100 || chemistry > 100 || maths > 100) {
                    System.out.println("Invalid marks. Enter values from 0 to 100.");
                }
            } while (physics < 0 || chemistry < 0 || maths < 0
                    || physics > 100 || chemistry > 100 || maths > 100);

            percentages[index] = (physics + chemistry + maths) / 3.0;
            if (percentages[index] >= 90) {
                grades[index] = 'A';
            } else if (percentages[index] >= 75) {
                grades[index] = 'B';
            } else if (percentages[index] >= 60) {
                grades[index] = 'C';
            } else if (percentages[index] >= 40) {
                grades[index] = 'D';
            } else {
                grades[index] = 'F';
            }

            System.out.println("Student " + (index + 1)
                    + ": Marks=" + physics + ", " + chemistry + ", " + maths
                    + ", Percentage=" + percentages[index]
                    + ", Grade=" + grades[index]);
        }
        input.close();
    }
}
