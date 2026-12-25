
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {

            new Employee("Ama Mensah", "EMP001", 3000.00),

            new HourlyEmployee("Kwame Asante", "EMP002",
                               20.00, 170),

            new CommissionEmployee("Akosua Boateng", "EMP003",
                                   2000.00, 10000.00, 0.05),

            new Intern("Yaw Owusu", "EMP004")
        };

        System.out.println("===== EMPLOYEE PAYROLL REPORT =====");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println("\n===== TOTAL PAYROLL =====");

        System.out.printf("Total Payroll: GHS %.2f%n",
                          Payroll.totalPayroll(employees));

        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.printf("Default Bonus (10%%): GHS %.2f%n",
                          Payroll.calculateBonus(employees[0]));

        System.out.printf("Custom Bonus (15%%): GHS %.2f%n",
                          Payroll.calculateBonus(employees[0], 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : employees) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
