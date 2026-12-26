import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        // Create a Scanner to read the person's age.
        Scanner input = new Scanner(System.in);

        // Read the age.
        int age = input.nextInt();

        // Check the voting eligibility and display the result.
        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age
                    + " and cannot vote.");
        }

        // Close the Scanner.
        input.close();
    }
}
