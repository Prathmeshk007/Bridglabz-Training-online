class slab {
    public static void main(String[] args) {
        double usage = 55, bill=0;

        if (usage <= 20) {
            bill = usage * 15;
        } else if (usage <= 50) {
            bill = 20 * 15 + (usage - 20) * 28;
        } else {
            bill = 20 * 15 + 30 * 28 + (usage - 50) * 42;
        }

        if (usage < 15) {
            bill -= 100;
        } else if (usage > 60) {
            bill += bill * 0.12;
        }

        System.out.printf("Total Bill: Rs %.2f", bill);
    }
}