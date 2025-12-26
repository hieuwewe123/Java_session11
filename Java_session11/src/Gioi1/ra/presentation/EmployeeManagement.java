package Gioi1.ra.presentation;

import Gioi1.ra.employee.*;

import java.util.Scanner;

public class EmployeeManagement {
    private static final int MAX_EMPLOYEES = 100;
    private static Employee[] employees = new Employee[MAX_EMPLOYEES];
    private static int empCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Thêm dữ liệu mẫu để test
        employees[empCount++] = new FullTimeEmployee(1, "Nguyễn Văn An", 15000000);
        employees[empCount++] = new FullTimeEmployee(2, "Trần Thị Bình", 20000000);
        employees[empCount++] = new PartTimeEmployee(3, "Lê Văn Cường", 120.5);
        employees[empCount++] = new PartTimeEmployee(4, "Phạm Thị Dung", 85.0);
        employees[empCount++] = new FullTimeEmployee(5, "Hoàng Văn Em", 18000000);

        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║         QUẢN LÝ NHÂN VIÊN & LƯƠNG        ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. Hiển thị danh sách nhân viên          ║");
            System.out.println("║ 2. Thêm nhân viên mới                    ║");
            System.out.println("║ 3. Tính tổng quỹ lương công ty           ║");
            System.out.println("║ 4. Tính tổng tiền thưởng                 ║");
            System.out.println("║ 5. Thoát                                 ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1: displayAllEmployees(); break;
                case 2: addNewEmployee(); break;
                case 3: calculateTotalSalary(); break;
                case 4: calculateTotalBonus(); break;
                case 5: System.out.println("Tạm biệt!"); return;
                default: System.out.println("Vui lòng chọn từ 1-5!");
            }
        }
    }

    private static void displayAllEmployees() {
        if (empCount == 0) {
            System.out.println("Chưa có nhân viên nào!");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                      DANH SÁCH NHÂN VIÊN                                       ║");
        System.out.println("╠══════╦═══════════════════════════╦══════════════╦═════════════════╦══════════════════════════╣");
        System.out.println("║ ID   ║           HỌ TÊN          ║   LOẠI NV    ║      LƯƠNG      ║         THƯỞNG / GHI CHÚ        ║");
        System.out.println("╠══════╬═══════════════════════════╬══════════════╬═════════════════╬══════════════════════════╣");

        for (int i = 0; i < empCount; i++) {
            employees[i].showInfo();
        }

        System.out.println("╚══════╩═══════════════════════════╩══════════════╩═════════════════╩══════════════════════════╝");
    }

    private static void addNewEmployee() {
        if (empCount >= MAX_EMPLOYEES) {
            System.out.println("Danh sách nhân viên đã đầy!");
            return;
        }

        System.out.print("Nhập ID nhân viên: ");
        int id = Integer.parseInt(scanner.nextLine());

        // Kiểm tra ID trùng
        for (int i = 0; i < empCount; i++) {
            if (employees[i].getId() == id) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập tên nhân viên: ");
        String name = scanner.nextLine();

        System.out.println("\nChọn loại nhân viên:");
        System.out.println("1. Nhân viên Full-time (có thưởng)");
        System.out.println("2. Nhân viên Part-time (lương giờ)");
        System.out.print("Lựa chọn: ");
        int type = Integer.parseInt(scanner.nextLine());

        Employee newEmp = null;

        if (type == 1) {
            System.out.print("Nhập lương cơ bản (VNĐ): ");
            double basicSalary = Double.parseDouble(scanner.nextLine());
            newEmp = new FullTimeEmployee(id, name, basicSalary);
        } else if (type == 2) {
            System.out.print("Nhập số giờ làm trong tháng: ");
            double hours = Double.parseDouble(scanner.nextLine());
            newEmp = new PartTimeEmployee(id, name, hours);
        } else {
            System.out.println("Loại không hợp lệ!");
            return;
        }

        employees[empCount++] = newEmp;
        System.out.println("Thêm nhân viên thành công!");
    }

    private static void calculateTotalSalary() {
        double total = 0;
        for (int i = 0; i < empCount; i++) {
            total += employees[i].calculateSalary();
        }
        System.out.printf("\nTỔNG QUỸ LƯƠNG CÔNG TY: %,15.0f VNĐ\n", total);
    }

    private static void calculateTotalBonus() {
        double totalBonus = 0;
        for (int i = 0; i < empCount; i++) {
            if (employees[i] instanceof BonusEligible) {
                totalBonus += ((BonusEligible) employees[i]).calculateBonus();
            }
        }
        System.out.printf("\nTỔNG TIỀN THƯỞNG (chỉ Full-time): %,12.0f VNĐ\n", totalBonus);
    }
}