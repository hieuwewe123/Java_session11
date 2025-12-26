package Kha1.ra.presentation;

import Kha1.ra.geometry.*;

import java.util.Scanner;

public class GeometryManagement {
    private static final int MAX_SHAPES = 100;
    private static Shape[] shapes = new Shape[MAX_SHAPES];
    private static int shapeCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
         shapes[shapeCount++] = new Rectangle("Hình chữ nhật 1", 8, 5);
        shapes[shapeCount++] = new Circle("Hình tròn 1", 5);
        shapes[shapeCount++] = new Rectangle("Hình chữ nhật 2", 10, 6);
        shapes[shapeCount++] = new Circle("Hình tròn 2", 7);

        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║         HỆ THỐNG QUẢN LÝ HÌNH HỌC           ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║ 1. Hiển thị thông tin tất cả hình học        ║");
            System.out.println("║ 2. Vẽ tất cả hình học                        ║");
            System.out.println("║ 3. Thêm hình học mới                         ║");
            System.out.println("║ 4. Tính tổng diện tích                       ║");
            System.out.println("║ 5. Tìm hình có diện tích lớn nhất            ║");
            System.out.println("║ 6. Thoát                                     ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1: displayAllShapesInfo(); break;
                case 2: drawAllShapes(); break;
                case 3: addNewShape(); break;
                case 4: calculateTotalArea(); break;
                case 5: findLargestArea(); break;
                case 6:
                    System.out.println("Tạm biệt! Cảm ơn bạn đã sử dụng hệ thống!");
                    return;
                default:
                    System.out.println("Vui lòng chọn từ 1-6!");
            }
        }
    }

    private static void displayAllShapesInfo() {
        if (shapeCount == 0) {
            System.out.println("Chưa có hình học nào!");
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║                  THÔNG TIN HÌNH HỌC                  ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║ Tên hình           Diện tích       Chu vi            ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");

        for (int i = 0; i < shapeCount; i++) {
            System.out.print("║ ");
            shapes[i].displayInfo();
        }

        System.out.println("╚══════════════════════════════════════════════════════╝");
    }

    private static void drawAllShapes() {
        if (shapeCount == 0) {
            System.out.println("Chưa có hình học nào để vẽ!");
            return;
        }

        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("                    VẼ TẤT CẢ HÌNH HỌC                  ");
        System.out.println("═══════════════════════════════════════════════════════\n");

        for (int i = 0; i < shapeCount; i++) {
            System.out.println("=== HÌNH " + (i + 1) + " ===");
            if (shapes[i] instanceof Drawable) {
                ((Drawable) shapes[i]).draw();
            } else {
                System.out.println("Hình này không hỗ trợ vẽ!\n");
            }
        }
    }

    private static void addNewShape() {
        if (shapeCount >= MAX_SHAPES) {
            System.out.println("Danh sách hình học đã đầy!");
            return;
        }

        System.out.println("\nChọn loại hình học để thêm:");
        System.out.println("1. Hình chữ nhật (Rectangle)");
        System.out.println("2. Hình tròn (Circle)");
        System.out.print("Lựa chọn: ");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập tên hình (vd: Hình chữ nhật 3): ");
        String name = scanner.nextLine();

        Shape newShape = null;
        if (type == 1) {
            System.out.print("Nhập chiều rộng: ");
            double width = Double.parseDouble(scanner.nextLine());
            System.out.print("Nhập chiều cao: ");
            double height = Double.parseDouble(scanner.nextLine());
            newShape = new Rectangle(name, width, height);
        } else if (type == 2) {
            System.out.print("Nhập bán kính: ");
            double radius = Double.parseDouble(scanner.nextLine());
            newShape = new Circle(name, radius);
        } else {
            System.out.println("Loại hình không hợp lệ!");
            return;
        }

        shapes[shapeCount++] = newShape;
        System.out.println("Thêm hình học thành công!\n");
    }

    private static void calculateTotalArea() {
        if (shapeCount == 0) {
            System.out.println("Chưa có hình học nào!");
            return;
        }

        double totalArea = 0;
        for (int i = 0; i < shapeCount; i++) {
            totalArea += shapes[i].getArea();
        }
        System.out.printf("\nTỔNG DIỆN TÍCH TẤT CẢ HÌNH: %12.2f đơn vị²\n", totalArea);
    }

    private static void findLargestArea() {
        if (shapeCount == 0) {
            System.out.println("Chưa có hình học nào!");
            return;
        }

        int maxIndex = 0;
        double maxArea = shapes[0].getArea();
        for (int i = 1; i < shapeCount; i++) {
            if (shapes[i].getArea() > maxArea) {
                maxArea = shapes[i].getArea();
                maxIndex = i;
            }
        }

        System.out.println("\nHÌNH CÓ DIỆN TÍCH LỚN NHẤT:");
        System.out.print("║ ");
        shapes[maxIndex].displayInfo();
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }
}