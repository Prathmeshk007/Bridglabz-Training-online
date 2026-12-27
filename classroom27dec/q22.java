import java.util.Scanner;

public class q22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        String[] fizzBuzzResults = new String[number + 1];
        for (int position = 0; position <= number; position++) {
            if (position % 3 == 0 && position % 5 == 0) {
                fizzBuzzResults[position] = "FizzBuzz";
            } else if (position % 3 == 0) {
                fizzBuzzResults[position] = "Fizz";
            } else if (position % 5 == 0) {
                fizzBuzzResults[position] = "Buzz";
            } else {
                fizzBuzzResults[position] = Integer.toString(position);
            }
        }

        for (int position = 0; position < fizzBuzzResults.length; position++) {
            System.out.println("Position " + position + " = "
                    + fizzBuzzResults[position]);
        }
        input.close();
    }
}
