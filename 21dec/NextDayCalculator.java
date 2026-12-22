public class NextDayCalculator {
    public static void main(String[] args) {
        int day = Integer.parseInt(args[0]);
        int month = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        int daysInMonth = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else if (month == 2) {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        }

        day = day + 1;
        if (day > daysInMonth) {
            day = 1;
            month = month + 1;
            if (month > 12) {
                month = 1;
                year = year + 1;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
    }
}