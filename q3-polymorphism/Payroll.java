
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 3 - Polymorphism
 */

public class Payroll {

    public static double totalPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Default bonus is 10% of the employee's pay.
    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    // Allows a custom bonus percentage.
    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * (percent / 100);
    }

    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() +
                   " worked " + hourly.getHoursWorked() + " hours.";
        }

        if (employee instanceof CommissionEmployee commission) {
            return employee.getName() +
                   " made sales worth GHS " +
                   String.format("%.2f", commission.getSalesTotal()) + ".";
        }

        return employee.getName() +
               " receives fixed monthly pay of GHS " +
               String.format("%.2f", employee.calculatePay()) + ".";
    }
}
