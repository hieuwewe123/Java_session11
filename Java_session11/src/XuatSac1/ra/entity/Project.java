package XuatSac1.ra.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee[] employees;
    private int empCount;
    private ProjectStatus status;
    private static final int MAX_EMPLOYEES = 20;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Project() {
        this.employees = new Employee[MAX_EMPLOYEES];
        this.empCount = 0;
    }

     public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Employee[] getEmployees() { return employees; }
    public int getEmpCount() { return empCount; }
    public void setEmpCount(int empCount) { this.empCount = empCount; }
    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }

    public void inputData(Scanner scanner, Project[] arrProject, int projIndex, Employee[] arrEmp, int empIndex) {
         while (true) {
            System.out.print("Nhập mã dự án (P + 4 số, vd: P0001): ");
            this.projectId = scanner.nextLine().trim();
            if (this.projectId.matches("^P\\d{4}$")) {
                boolean exists = false;
                for (int i = 0; i < projIndex; i++) {
                    if (arrProject[i].getProjectId().equals(this.projectId)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) break;
                else System.out.println("Mã dự án đã tồn tại!");
            } else {
                System.out.println("Mã phải đúng định dạng Pxxxx!");
            }
        }

         while (true) {
            System.out.print("Nhập tên dự án (10-50 ký tự): ");
            this.projectName = scanner.nextLine().trim();
            if (this.projectName.length() >= 10 && this.projectName.length() <= 50) {
                boolean exists = false;
                for (int i = 0; i < projIndex; i++) {
                    if (arrProject[i].getProjectName().equalsIgnoreCase(this.projectName)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) break;
                else System.out.println("Tên dự án đã tồn tại!");
            } else {
                System.out.println("Tên phải từ 10-50 ký tự!");
            }
        }

         while (true) {
            System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
            try {
                this.startDate = LocalDate.parse(scanner.nextLine().trim(), DATE_FORMAT);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Định dạng ngày không đúng!");
            }
        }

         while (true) {
            System.out.print("Nhập ngày kết thúc (dd/MM/yyyy): ");
            try {
                this.endDate = LocalDate.parse(scanner.nextLine().trim(), DATE_FORMAT);
                if (!this.endDate.isBefore(this.startDate)) {
                    break;
                } else {
                    System.out.println("Ngày kết thúc phải >= ngày bắt đầu!");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Định dạng ngày không đúng!");
            }
        }

         System.out.println("Chọn trạng thái dự án:");
        System.out.println("1. PLANNING");
        System.out.println("2. RUNNING");
        System.out.println("3. FINISHED");
        while (true) {
            System.out.print("Lựa chọn (1-3): ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": this.status = ProjectStatus.PLANNING; break;
                case "2": this.status = ProjectStatus.RUNNING; break;
                case "3": this.status = ProjectStatus.FINISHED; break;
                default: System.out.println("Chọn 1-3!"); continue;
            }
            break;
        }

         if (empIndex == 0) {
            System.out.println("Chưa có nhân viên nào để gán!");
            return;
        }

        System.out.print("Nhập số lượng nhân viên tham gia dự án: ");
        this.empCount = Integer.parseInt(scanner.nextLine().trim());
        if (this.empCount > MAX_EMPLOYEES) {
            System.out.println("Tối đa " + MAX_EMPLOYEES + " nhân viên!");
            this.empCount = MAX_EMPLOYEES;
        }

        for (int i = 0; i < this.empCount; i++) {
            System.out.println("\n--- GÁN NHÂN VIÊN THỨ " + (i + 1) + " ---");
            System.out.println("Danh sách nhân viên:");
            for (int j = 0; j < empIndex; j++) {
                arrEmp[j].displayData();
            }
            while (true) {
                System.out.print("Nhập mã nhân viên: ");
                String empId = scanner.nextLine().trim();
                boolean found = false;
                for (int j = 0; j < empIndex; j++) {
                    if (arrEmp[j].getEmployeeId().equals(empId)) {
                        // Kiểm tra trùng trong dự án
                        boolean duplicate = false;
                        for (int k = 0; k < i; k++) {
                            if (this.employees[k].getEmployeeId().equals(empId)) {
                                duplicate = true;
                                break;
                            }
                        }
                        if (!duplicate) {
                            this.employees[i] = arrEmp[j];
                            found = true;
                            break;
                        } else {
                            System.out.println("Nhân viên đã được gán vào dự án này!");
                        }
                    }
                }
                if (found) break;
                else System.out.println("Không tìm thấy nhân viên!");
            }
        }
    }

    public void displayData() {
        System.out.printf("| %-8s | %-30s | %10s | %10s | %-10s | %2d nhân viên |\n",
                projectId,
                projectName.length() > 30 ? projectName.substring(0, 27) + "..." : projectName,
                startDate.format(DATE_FORMAT),
                endDate.format(DATE_FORMAT),
                status,
                empCount);
    }

    public void displayDetail() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.printf("║ DỰ ÁN: %-8s | TÊN: %-40s ║\n", projectId, projectName);
        System.out.printf("║ NGÀY BẮT ĐẦU: %10s | NGÀY KẾT THÚC: %10s | TRẠNG THÁI: %-10s ║\n",
                startDate.format(DATE_FORMAT), endDate.format(DATE_FORMAT), status);
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        if (empCount == 0) {
            System.out.println("║                          Chưa có nhân viên tham gia                  ║");
        } else {
            System.out.println("║ STT | MÃ NV    | TÊN NHÂN VIÊN                  | VAI TRÒ   | LƯƠNG          ║");
            System.out.println("╠═════╪══════════╪════════════════════════════════╪═══════════╪════════════════╣");
            for (int i = 0; i < empCount; i++) {
                System.out.printf("║ %3d | %-8s | %-30s | %-9s | %,14.0f VNĐ ║\n",
                        i+1,
                        employees[i].getEmployeeId(),
                        employees[i].getEmployeeName().length() > 30 ? employees[i].getEmployeeName().substring(0,27)+"..." : employees[i].getEmployeeName(),
                        employees[i].getRole(),
                        employees[i].getSalary());
            }
        }
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
}