public class q4 {
    public static void main(String[] args) {
        int hour = Integer.parseInt(args[0]);
        int minute = Integer.parseInt(args[1]);

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double diff = hourAngle - minuteAngle;
        if (diff < 0) {
            diff = -diff;
        }
        if (diff > 180) {
            diff = 360.0 - diff;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute + " -> " + diff + " degrees");
    }
}public class ClockAngle {
    public static void main(String[] args) {
        int hour = Integer.parseInt(args[0]);
        int minute = Integer.parseInt(args[1]);

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double diff = hourAngle - minuteAngle;
        if (diff < 0) {
            diff = -diff;
        }
        if (diff > 180) {
            diff = 360.0 - diff;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute + " -> " + diff + " degrees");
    }
}