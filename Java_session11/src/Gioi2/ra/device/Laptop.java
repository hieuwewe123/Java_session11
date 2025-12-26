package Gioi2.ra.device;

public class Laptop extends Device implements Connectable, Chargeable {

    public Laptop() {}

    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Laptop [" + getName() + "] đang khởi động... Quạt tản nhiệt quay.");
    }

    @Override
    public void turnOff() {
        System.out.println("Laptop [" + getName() + "] đang tắt máy... Đóng tất cả ứng dụng.");
    }

    @Override
    public void connectWifi() {
        System.out.println("Laptop [" + getName() + "] đã kết nối WiFi. Sẵn sàng làm việc!");
    }

    @Override
    public void charge() {
        System.out.println("Laptop [" + getName() + "] đang sạc pin... Pin đang đầy dần.");
    }
}