public class q7 {
    public static void main(String[] args) {
        // Validate that month and day were supplied on the command line.
        if (args.length < 2) {
            System.out.println("Not a Spring Season");
            return;
        }

        // Read month and day from command-line arguments.
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check whether the date falls from March 20 through June 20.
        boolean isSpringSeason =
                (month == 3 && day >= 20)
                        || (month == 4)
                        || (month == 5)
                        || (month == 6 && day <= 20);

        // Print the result.
        if (isSpringSeason) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
