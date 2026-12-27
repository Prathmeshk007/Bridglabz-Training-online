import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] ages = new int[10];

        for (int index = 0; index < ages.length; index++) {
            System.out.print("Enter age of student " + (index + 1) + ": ");
            ages[index] = input.nextInt();
        }

        for (int index = 0; index < ages.length; index++) {
            if (ages[index] < 0) {
                System.out.println("The student with the age " + ages[index] + " has invalid age");
            } else if (ages[index] >= 18) {
                System.out.println("The student with the age " + ages[index] + " can vote");
            } else {
                System.out.println("The student with the age " + ages[index] + " cannot vote");
            }
        }
        input.close();
    }
}
