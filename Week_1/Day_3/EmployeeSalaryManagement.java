import java.util.Scanner;

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numEmployees = 3;

        // Arrays to store data for each employee
        String[] names = new String[numEmployees];
        double[] basicSalary = new double[numEmployees];
        double[] allowances = new double[numEmployees];
        double[] bonus = new double[numEmployees];
        double[] taxPercentage = new double[numEmployees];

        // Input section
        for (int i = 0; i < numEmployees; i++) {
            System.out.println("\n--- Enter details for Employee " + (i + 1) + " ---");

            System.out.print("Employee Name: ");
            names[i] = scanner.nextLine();

            System.out.print("Basic Salary: ");
            basicSalary[i] = scanner.nextDouble();

            System.out.print("Allowances: ");
            allowances[i] = scanner.nextDouble();

            System.out.print("Bonus: ");
            bonus[i] = scanner.nextDouble();

            System.out.print("Tax Percentage: ");
            taxPercentage[i] = scanner.nextDouble();

            scanner.nextLine(); // consume leftover newline before next name input
        }

        // Output section - Salary Slips
        System.out.println("\n\n============================");
        System.out.println("   ALL SALARY SLIPS");
        System.out.println("============================");

        for (int i = 0; i < numEmployees; i++) {
            double grossSalary = basicSalary[i] + allowances[i] + bonus[i];
            double taxAmount = grossSalary * taxPercentage[i] / 100;
            double netSalary = grossSalary - taxAmount;

            System.out.println("\n============================");
            System.out.println("     Employee Salary Slip");
            System.out.println("============================");
            System.out.println("Employee Name : " + names[i]);
            System.out.println("Basic Salary  : " + basicSalary[i]);
            System.out.println("Allowances    : " + allowances[i]);
            System.out.println("Bonus         : " + bonus[i]);
            System.out.println("Gross Salary  : " + grossSalary);
            System.out.println("Tax (" + taxPercentage[i] + "%)   : " + taxAmount);
            System.out.println("Net Salary    : " + netSalary);
            System.out.println("============================");
        }

        scanner.close();
    }
}