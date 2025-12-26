package Gioi2.ra.device;

public class SmartPhone extends Device implements Connectable, Chargeable {

    public SmartPhone() {}

    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("SmartPhone [" + getName() + "] đang khởi động... Màn hình sáng lên!");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartPhone [" + getName() + "] đang tắt... Tạm biệt!");
    }

    @Override
    public void connectWifi() {
        System.out.println("SmartPhone [" + getName() + "] đã kết nối WiFi thành công.");
    }

    @Override
    public void charge() {
        System.out.println("SmartPhone [" + getName() + "] đang sạc pin... Pin tăng dần.");
    }
}
