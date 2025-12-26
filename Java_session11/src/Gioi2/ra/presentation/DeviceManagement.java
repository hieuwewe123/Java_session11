package Gioi2.ra.presentation;

import Gioi2.ra.device.*;

import java.util.Scanner;

public class DeviceManagement {
    private static final int MAX_DEVICES = 100;
    private static Device[] devices = new Device[MAX_DEVICES];
    private static int deviceCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
         devices[deviceCount++] = new SmartPhone(1, "iPhone 15 Pro");
        devices[deviceCount++] = new Laptop(2, "MacBook Pro M3");
        devices[deviceCount++] = new Television(3, "Samsung QLED 65 inch");
        devices[deviceCount++] = new SmartPhone(4, "Galaxy S24 Ultra");

        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║      QUẢN LÝ THIẾT BỊ ĐIỆN TỬ         ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Hiển thị danh sách thiết bị         ║");
            System.out.println("║ 2. Bật thiết bị                        ║");
            System.out.println("║ 3. Tắt thiết bị                        ║");
            System.out.println("║ 4. Kết nối WiFi (nếu hỗ trợ)           ║");
            System.out.println("║ 5. Sạc pin (nếu hỗ trợ)                ║");
            System.out.println("║ 6. Thêm thiết bị mới                   ║");
            System.out.println("║ 7. Thoát                               ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: displayAllDevices(); break;
                case 2: turnOnDevice(); break;
                case 3: turnOffDevice(); break;
                case 4: connectWifiDevice(); break;
                case 5: chargeDevice(); break;
                case 6: addNewDevice(); break;
                case 7: System.out.println("Tạm biệt!"); return;
                default: System.out.println("Vui lòng chọn từ 1-7!");
            }
        }
    }

    private static void displayAllDevices() {
        if (deviceCount == 0) {
            System.out.println("Chưa có thiết bị nào!");
            return;
        }
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║                  DANH SÁCH THIẾT BỊ                  ║");
        System.out.println("╠══════╦══════════════════════╦══════════════════════╣");
        System.out.println("║ ID   ║ Tên thiết bị         ║ Loại thiết bị        ║");
        System.out.println("╠══════╬══════════════════════╬══════════════════════╣");
        for (int i = 0; i < deviceCount; i++) {
            devices[i].displayInfo();
        }
        System.out.println("╚══════╩══════════════════════╩══════════════════════╝");
    }

    private static void turnOnDevice() {
        Device device = selectDevice();
        if (device != null) {
            device.turnOn();
        }
    }

    private static void turnOffDevice() {
        Device device = selectDevice();
        if (device != null) {
            device.turnOff();
        }
    }

    private static void connectWifiDevice() {
        Device device = selectDevice();
        if (device != null) {
            if (device instanceof Connectable) {
                ((Connectable) device).connectWifi();
            } else {
                System.out.println("Thiết bị [" + device.getName() + "] không hỗ trợ kết nối WiFi!");
            }
        }
    }

    private static void chargeDevice() {
        Device device = selectDevice();
        if (device != null) {
            if (device instanceof Chargeable) {
                ((Chargeable) device).charge();
            } else {
                System.out.println("Thiết bị [" + device.getName() + "] không hỗ trợ sạc pin!");
            }
        }
    }

    private static void addNewDevice() {
        if (deviceCount >= MAX_DEVICES) {
            System.out.println("Danh sách đã đầy!");
            return;
        }

        System.out.println("\nChọn loại thiết bị để thêm:");
        System.out.println("1. SmartPhone");
        System.out.println("2. Laptop");
        System.out.println("3. Television");
        System.out.print("Lựa chọn: ");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập ID thiết bị: ");
        int id = Integer.parseInt(scanner.nextLine());

         for (int i = 0; i < deviceCount; i++) {
            if (devices[i].getId() == id) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập tên thiết bị: ");
        String name = scanner.nextLine();

        Device newDevice = null;
        switch (type) {
            case 1: newDevice = new SmartPhone(id, name); break;
            case 2: newDevice = new Laptop(id, name); break;
            case 3: newDevice = new Television(id, name); break;
            default: System.out.println("Loại không hợp lệ!"); return;
        }

        devices[deviceCount++] = newDevice;
        System.out.println("Thêm thiết bị thành công!");
    }

     private static Device selectDevice() {
        if (deviceCount == 0) {
            System.out.println("Chưa có thiết bị nào!");
            return null;
        }
        displayAllDevices();
        System.out.print("Nhập ID thiết bị: ");
        int id = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < deviceCount; i++) {
            if (devices[i].getId() == id) {
                return devices[i];
            }
        }
        System.out.println("Không tìm thấy thiết bị với ID = " + id);
        return null;
    }
}