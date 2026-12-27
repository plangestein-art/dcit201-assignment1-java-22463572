package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism;

 
/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "STF001", 3000),
            new HourlyEmployee("Kojo Asante", "STF002", 20, 170),
            new CommissionEmployee("Abena Owusu", "STF003",
                    2000, 10000, 0.05),
            new Intern("Yaw Boateng", "STF004")
        };

        System.out.println("STAFF PAYROLL");
        System.out.println("==============================");

        // Print every employee
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("==============================");

        // Total payroll
        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Bonus calculations for the first employee
        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("==============================");

        // Describe every employee
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}

