package Kha1.ra.geometry;

public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Phương thức trừu tượng - bắt buộc các lớp con triển khai
    public abstract double getArea();
    public abstract double getPerimeter();

    // Phương thức chung - hiển thị thông tin cơ bản
    public void displayInfo() {
        System.out.printf("Hình %-12s | Diện tích: %10.2f | Chu vi: %10.2f\n",
                name, getArea(), getPerimeter());
    }
}