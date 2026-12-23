import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akosua Frimpong", "E001", 4500),
                new HourlyEmployee("Yaw Owusu", "E002", 20, 172),
                new CommissionEmployee("Esi Quaye", "E003", 2000, 30000, 0.05),
                new Intern("Kwame Asante", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf(Locale.US, "%nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        Employee chosen = staff[2];
        System.out.printf(Locale.US, "Default bonus (10%%) for %s: GHS %.2f%n",
                chosen.getName(), Payroll.calculateBonus(chosen));
        System.out.printf(Locale.US, "15%% bonus for %s: GHS %.2f%n%n",
                chosen.getName(), Payroll.calculateBonus(chosen, 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
