import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int employeeCount = 10;
        double[] salaries = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];
        double[] bonuses = new double[employeeCount];

        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;
        double totalBonus = 0.0;

        // Read and validate all employee details.
        for (int index = 0; index < employeeCount; index++) {
            while (true) {
                System.out.print("Enter salary for employee " + (index + 1) + ": ");
                salaries[index] = input.nextDouble();
                System.out.print("Enter years of service for employee " + (index + 1) + ": ");
                yearsOfService[index] = input.nextDouble();

                if (salaries[index] >= 0 && yearsOfService[index] >= 0) {
                    break;
                }
                System.out.println("Invalid input. Salary and years of service must be non-negative.");
            }
        }

        // Calculate bonus and update salary for every employee.
        for (int index = 0; index < employeeCount; index++) {
            double bonusRate = yearsOfService[index] > 5 ? 0.05 : 0.02;
            bonuses[index] = salaries[index] * bonusRate;
            newSalaries[index] = salaries[index] + bonuses[index];
            totalBonus += bonuses[index];
            totalOldSalary += salaries[index];
            totalNewSalary += newSalaries[index];
        }

        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total old salary: " + totalOldSalary);
        System.out.println("Total new salary: " + totalNewSalary);
        input.close();
    }
}
