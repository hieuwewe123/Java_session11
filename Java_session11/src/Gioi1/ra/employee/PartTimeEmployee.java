package Gioi1.ra.employee;

public class PartTimeEmployee extends Employee {
    private double workingHours;
    private double hourlyRate = 100000;

    public PartTimeEmployee() {}

    public PartTimeEmployee(int id, String name, double workingHours) {
        super(id, name);
        this.workingHours = workingHours;
    }

    public double getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(double workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate; // Lương = giờ làm × mức lương/giờ
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf(" | Giờ làm: %6.1f | Không thưởng       |\n", workingHours);
    }
}