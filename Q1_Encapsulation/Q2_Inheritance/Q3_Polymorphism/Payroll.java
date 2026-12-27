package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism;

 
/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 3 - Polymorphism
 */

public class Payroll {

    // Calculate the total pay of all employees
    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Default bonus: 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Bonus using a specified percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    // Describe each employee according to their type
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal());
        }

        if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend.";
        }

        return e.getName() + " receives a monthly salary.";
    }
}

