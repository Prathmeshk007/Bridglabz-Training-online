public class q2 {
    public static void main(String[] args) {
        char zone = args[0].charAt(0);
        double weight = Double.parseDouble(args[1]);
        boolean hazardous = Boolean.parseBoolean(args[2]);
        boolean priority = Boolean.parseBoolean(args[3]);

        int rate = 0;
        if (zone == 'N') rate = 12;
        else if (zone == 'S') rate = 15;
        else if (zone == 'E') rate = 18;
        else if (zone == 'W') rate = 14;

        double baseCharge = weight * rate;

        double heavyFee = 0.0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0.0;
        if (hazardous) {
            hazardFee = 500.0;
        }

        double total = baseCharge + heavyFee + hazardFee;
        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)  : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total   : Rs %.2f%n", total);
    }
}