package Salary;
import javax.swing.JOptionPane;

public class SalaryApp {
    public static void main(String[] args) {
        // variables
        double baseSalary;
        double overtimeHours;
        double overtimeRate;
        double totalPay;

        // objects
        Salary s;
        s = new Salary();

        // inputs
        baseSalary = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter base salary"));
        overtimeHours = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter overtime hours"));
        overtimeRate = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter overtime rate per hour"));

        // set
        s.setBaseSalary(baseSalary);
        s.setOvertimeHours(overtimeHours);
        s.setOvertimeRate(overtimeRate);

        // compute
        s.computeTotalPay();

        // get
        totalPay = s.getTotalPay();

        // output
        JOptionPane.showMessageDialog(null, "Total salary is " + totalPay);
    }
}

/*
 * Package-private Salary class added so this single file compiles and runs
 * even when it's not part of an IDE project.
 */
class Salary {
    private double baseSalary;
    private double overtimeHours;
    private double overtimeRate;
    private double totalPay;

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public void setOvertimeHours(double overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public void setOvertimeRate(double overtimeRate) {
        this.overtimeRate = overtimeRate;
    }

    public void computeTotalPay() {
        this.totalPay = this.baseSalary + (this.overtimeHours * this.overtimeRate);
    }

    public double getTotalPay() {
        return this.totalPay;
    }
}
