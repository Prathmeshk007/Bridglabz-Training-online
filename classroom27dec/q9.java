import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Invalid number of students.");
            input.close();
            return;
        }

        double[][] marks = new double[numberOfStudents][3];
        double[] percentages = new double[numberOfStudents];
        char[] grades = new char[numberOfStudents];

        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            for (int subjectIndex = 0; subjectIndex < 3; subjectIndex++) {
                do {
                    if (subjectIndex == 0) {
                        System.out.print("Enter Physics marks for student "
                                + (studentIndex + 1) + ": ");
                    } else if (subjectIndex == 1) {
                        System.out.print("Enter Chemistry marks for student "
                                + (studentIndex + 1) + ": ");
                    } else {
                        System.out.print("Enter Maths marks for student "
                                + (studentIndex + 1) + ": ");
                    }
                    marks[studentIndex][subjectIndex] = input.nextDouble();
                    if (marks[studentIndex][subjectIndex] < 0
                            || marks[studentIndex][subjectIndex] > 100) {
                        System.out.println("Invalid marks. Enter a value from 0 to 100.");
                    }
                } while (marks[studentIndex][subjectIndex] < 0
                        || marks[studentIndex][subjectIndex] > 100);
            }

            double total = 0.0;
            for (int subjectIndex = 0; subjectIndex < marks[studentIndex].length; subjectIndex++) {
                total += marks[studentIndex][subjectIndex];
            }
            percentages[studentIndex] = total / marks[studentIndex].length;

            if (percentages[studentIndex] >= 90) {
                grades[studentIndex] = 'A';
            } else if (percentages[studentIndex] >= 75) {
                grades[studentIndex] = 'B';
            } else if (percentages[studentIndex] >= 60) {
                grades[studentIndex] = 'C';
            } else if (percentages[studentIndex] >= 40) {
                grades[studentIndex] = 'D';
            } else {
                grades[studentIndex] = 'F';
            }
        }

        for (int studentIndex = 0; studentIndex < numberOfStudents; studentIndex++) {
            System.out.println("Student " + (studentIndex + 1)
                    + ": Marks=" + marks[studentIndex][0] + ", "
                    + marks[studentIndex][1] + ", " + marks[studentIndex][2]
                    + ", Percentage=" + percentages[studentIndex]
                    + ", Grade=" + grades[studentIndex]);
        }
        input.close();
    }
}
