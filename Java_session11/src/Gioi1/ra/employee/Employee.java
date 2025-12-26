package Gioi1.ra.employee;

public abstract class Employee {
    private int id;
    private String name;

    public Employee() {}

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

     public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

     public abstract double calculateSalary();

     public void showInfo() {
        System.out.printf("| %-4d | %-25s | %-12s | %,15.0f VNĐ",
                id,
                name.length() > 25 ? name.substring(0, 22) + "..." : name,
                this.getClass().getSimpleName(),
                calculateSalary());
    }
}