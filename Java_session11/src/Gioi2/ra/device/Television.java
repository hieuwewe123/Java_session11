package Gioi2.ra.device;

public class Television extends Device implements Connectable {

    public Television() {}

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println("Television [" + getName() + "] đang bật... Hình ảnh hiện lên màn hình.");
    }

    @Override
    public void turnOff() {
        System.out.println("Television [" + getName() + "] đang tắt... Màn hình tối dần.");
    }

    @Override
    public void connectWifi() {
        System.out.println("Smart TV [" + getName() + "] đã kết nối WiFi. Có thể xem Netflix, YouTube.");
    }

 }