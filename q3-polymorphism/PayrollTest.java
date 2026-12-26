// Name: WORNAME CELESTINE AMI | ID: 22445216 | Q3

public class PayrollTest {
    public static void main(String[] args) {
        Employee salaried = new Employee("Ama Mensah", "ST-001", 4500.0);
        Employee hourly = new HourlyEmployee("Kwame Boateng", "ST-002", 35.0, 175.0);
        Employee commission = new CommissionEmployee("Esi Adjei", "ST-003", 2000.0, 15000.0, 0.08);
        Employee intern = new Intern("Kofi Owusu", "ST-004");

        Employee[] staff = { salaried, hourly, commission, intern };

        System.out.println("=== Staff Payroll ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus Calculations (for " + commission.getName() + ") ===");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(commission));
        System.out.printf("Custom (15%%): GHS %.2f%n", Payroll.calculateBonus(commission, 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}