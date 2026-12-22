public class LoanScreener {
    public static void main(String[] args) {
        int score = Integer.parseInt(args[0]);
        double income = Double.parseDouble(args[1]);
        double debtRatio = Double.parseDouble(args[2]);

        String decision;
        if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debtRatio <= 40.0) {
            decision = "Approved (Prime 9.0%)";
        } else if (score >= 600 && score <= 749 && debtRatio <= 35.0 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
    }
}