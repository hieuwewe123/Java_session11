package Gioi2.ra.device;

public abstract class Device {
    private int id;
    private String name;

    public Device() {}

    public Device(int id, String name) {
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

     public abstract void turnOn();
    public abstract void turnOff();

     public void displayInfo() {
        System.out.printf("| %-4d | %-20s | %-12s |\n", id, name, this.getClass().getSimpleName());
    }
}