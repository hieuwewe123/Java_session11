package Gioi1.ra.employee;

public class FullTimeEmployee extends Employee implements BonusEligible {
    private double basicSalary; // Lương cơ bản

    public FullTimeEmployee() {}

    public FullTimeEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    @Override
    public double calculateSalary() {
        return basicSalary; // Lương full-time = lương cơ bản
    }

    @Override
    public double calculateBonus() {
        return basicSalary * 0.2; // Thưởng 20% lương cơ bản
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf(" | Thưởng: %,12.0f VNĐ |\n", calculateBonus());
    }
}