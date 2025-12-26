package Kha1.ra.geometry;

public class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("  " + name + " được vẽ:");
        System.out.println("  ┌" + "─".repeat((int)width) + "┐");
        for (int i = 0; i < (int)height - 2; i++) {
            System.out.println("  │" + " ".repeat((int)width) + "│");
        }
        System.out.println("  └" + "─".repeat((int)width) + "┘");
        System.out.println("  (Chiều rộng: " + width + ", Chiều cao: " + height + ")\n");
    }
}
