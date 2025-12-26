package XuatSac1.ra.presentation;

import XuatSac1.ra.entity.Employee;
import XuatSac1.ra.entity.Project;
import XuatSac1.ra.entity.ProjectStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ProjectManagement {
    private static final int MAX_EMPLOYEES = 100;
    private static final int MAX_PROJECTS = 50;
    private static Employee[] employees = new Employee[MAX_EMPLOYEES];
    private static int empIndex = 0;
    private static Project[] projects = new Project[MAX_PROJECTS];
    private static int projIndex = 0;
    private static Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         QUẢN LÝ DỰ ÁN               ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Quản lý nhân viên                ║");
            System.out.println("║ 2. Quản lý dự án                    ║");
            System.out.println("║ 3. Thoát                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": employeeMenu(); break;
                case "2": projectMenu(); break;
                case "3": System.out.println("Tạm biệt!"); return;
                default: System.out.println("Vui lòng chọn 1-3!");
            }
        }
    }

    private static void employeeMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║          QUẢN LÝ NHÂN VIÊN          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Thêm mới nhân viên               ║");
            System.out.println("║ 2. Hiển thị danh sách nhân viên     ║");
            System.out.println("║ 3. Xóa nhân viên                    ║");
            System.out.println("║ 4. Tìm kiếm nhân viên theo tên      ║");
            System.out.println("║ 5. Thoát                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addEmployee(); break;
                case "2": displayEmployees(); break;
                case "3": deleteEmployee(); break;
                case "4": searchEmployeeByName(); break;
                case "5": return;
                default: System.out.println("Chọn 1-5!");
            }
        }
    }

    private static void addEmployee() {
        if (empIndex >= MAX_EMPLOYEES) {
            System.out.println("Danh sách nhân viên đã đầy!");
            return;
        }
        employees[empIndex] = new Employee();
        employees[empIndex].inputData(scanner, employees, empIndex);
        empIndex++;
        System.out.println("Thêm nhân viên thành công!");
    }

    private static void displayEmployees() {
        if (empIndex == 0) {
            System.out.println("Chưa có nhân viên nào!");
            return;
        }
        System.out.println("\n╔══════════╦════════════════════════════╦══════════╦═════════════════╗");
        System.out.println("║ MÃ NV    ║        TÊN NHÂN VIÊN      ║ VAI TRÒ ║      LƯƠNG      ║");
        System.out.println("╠══════════╬════════════════════════════╬══════════╬═════════════════╣");
        for (int i = 0; i < empIndex; i++) {
            employees[i].displayData();
        }
        System.out.println("╚══════════╩════════════════════════════╩══════════╩═════════════════╝");
    }

    private static void deleteEmployee() {
        System.out.print("Nhập mã nhân viên cần xóa: ");
        String id = scanner.nextLine();
        for (int i = 0; i < empIndex; i++) {
            if (employees[i].getEmployeeId().equals(id)) {
                 boolean inProject = false;
                for (int j = 0; j < projIndex; j++) {
                    for (int k = 0; k < projects[j].getEmpCount(); k++) {
                        if (projects[j].getEmployees()[k].getEmployeeId().equals(id)) {
                            inProject = true;
                            break;
                        }
                    }
                }
                if (inProject) {
                    System.out.println("Không thể xóa vì nhân viên đang tham gia dự án!");
                    return;
                }
                 for (int j = i; j < empIndex - 1; j++) {
                    employees[j] = employees[j + 1];
                }
                employees[--empIndex] = null;
                System.out.println("Xóa thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên!");
    }

    private static void searchEmployeeByName() {
        System.out.print("Nhập tên nhân viên cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        System.out.println("\nKẾT QUẢ TÌM KIẾM:");
        for (int i = 0; i < empIndex; i++) {
            if (employees[i].getEmployeeName().toLowerCase().contains(keyword)) {
                employees[i].displayData();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy nhân viên nào!");
    }

    private static void projectMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║            QUẢN LÝ DỰ ÁN            ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Thêm dự án                       ║");
            System.out.println("║ 2. Hiển thị danh sách dự án         ║");
            System.out.println("║ 3. Hiển thị chi tiết dự án          ║");
            System.out.println("║ 4. Thống kê nhân viên theo vai trò  ║");
            System.out.println("║ 5. Sắp xếp dự án theo thời gian     ║");
            System.out.println("║ 6. Thoát                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addProject(); break;
                case "2": displayProjects(); break;
                case "3": displayProjectDetail(); break;
                case "4": statisticByRole(); break;
                case "5": sortProjectsByDuration(); break;
                case "6": return;
                default: System.out.println("Chọn 1-6!");
            }
        }
    }

    private static void addProject() {
        if (projIndex >= MAX_PROJECTS) {
            System.out.println("Danh sách dự án đã đầy!");
            return;
        }
        projects[projIndex] = new Project();
        projects[projIndex].inputData(scanner, projects, projIndex, employees, empIndex);
        projIndex++;
        System.out.println("Thêm dự án thành công!");
    }

    private static void displayProjects() {
        if (projIndex == 0) {
            System.out.println("Chưa có dự án nào!");
            return;
        }
        System.out.println("\n╔══════════╦════════════════════════════════════╦════════════╦════════════╦════════════╦══════════════╗");
        System.out.println("║ MÃ DỰ ÁN ║             TÊN DỰ ÁN             ║ NGÀY BẮT ĐẦU║ NGÀY KẾT THÚC║ TRẠNG THÁI ║ NHÂN VIÊN   ║");
        System.out.println("╠══════════╬════════════════════════════════════╬════════════╬════════════╬════════════╬══════════════╣");
        for (int i = 0; i < projIndex; i++) {
            projects[i].displayData();
        }
        System.out.println("╚══════════╩════════════════════════════════════╩════════════╩════════════╩════════════╩══════════════╝");
    }

    private static void displayProjectDetail() {
        System.out.print("Nhập mã dự án cần xem chi tiết: ");
        String id = scanner.nextLine();
        for (int i = 0; i < projIndex; i++) {
            if (projects[i].getProjectId().equals(id)) {
                projects[i].displayDetail();
                return;
            }
        }
        System.out.println("Không tìm thấy dự án!");
    }

    private static void statisticByRole() {
        int[] count = new int[4]; // DEV, TESTER, PM, BA
        for (int i = 0; i < projIndex; i++) {
            for (int j = 0; j < projects[i].getEmpCount(); j++) {
                switch (projects[i].getEmployees()[j].getRole()) {
                    case DEV: count[0]++; break;
                    case TESTER: count[1]++; break;
                    case PM: count[2]++; break;
                    case BA: count[3]++; break;
                }
            }
        }
        System.out.println("\nTHỐNG KÊ NHÂN VIÊN THEO VAI TRÒ TRONG CÁC DỰ ÁN:");
        System.out.println("DEV    : " + count[0] + " nhân viên");
        System.out.println("TESTER : " + count[1] + " nhân viên");
        System.out.println("PM     : " + count[2] + " nhân viên");
        System.out.println("BA     : " + count[3] + " nhân viên");
    }

    private static void sortProjectsByDuration() {
         for (int i = 0; i < projIndex - 1; i++) {
            for (int j = i + 1; j < projIndex; j++) {
                long durationI = java.time.Duration.between(projects[i].getStartDate().atStartOfDay(),
                        projects[i].getEndDate().atStartOfDay()).toDays();
                long durationJ = java.time.Duration.between(projects[j].getStartDate().atStartOfDay(),
                        projects[j].getEndDate().atStartOfDay()).toDays();
                if (durationI < durationJ) {
                    Project temp = projects[i];
                    projects[i] = projects[j];
                    projects[j] = temp;
                }
            }
        }
        System.out.println("Đã sắp xếp dự án theo thời gian giảm dần!");
        displayProjects();
    }
}