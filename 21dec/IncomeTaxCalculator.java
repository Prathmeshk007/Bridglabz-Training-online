public class IncomeTaxCalculator {
    public static void main(String[] args) {
        double income = Double.parseDouble(args[0]);
        double tax = 0.0;

        if (income > 1200000) {
            tax = tax + (income - 1200000) * 0.15;
            tax = tax + (1200000 - 700000) * 0.10;
            tax = tax + (700000 - 300000) * 0.05;
        } else if (income > 700000) {
            tax = tax + (income - 700000) * 0.10;
            tax = tax + (700000 - 300000) * 0.05;
        } else if (income > 300000) {
            tax = tax + (income - 300000) * 0.05;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netTakeHome = income - totalTax;

        System.out.printf("Base Tax      : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%)     : Rs %.2f%n", cess);
        System.out.printf("Total Tax     : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netTakeHome);
    }
}