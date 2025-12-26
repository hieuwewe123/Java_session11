package XuatSac1.ra.entity;

import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private EmployeeRole role;
    private double salary;

    public Employee() {}

    public Employee(String employeeId, String employeeName, EmployeeRole role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

     public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
    public EmployeeRole getRole() { return role; }
    public void setRole(EmployeeRole role) { this.role = role; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void inputData(Scanner scanner, Employee[] arrEmp, int index) {
         while (true) {
            System.out.print("Nhập mã nhân viên (E + 4 số, vd: E0001): ");
            this.employeeId = scanner.nextLine().trim();
            if (this.employeeId.matches("^E\\d{4}$")) {
                boolean exists = false;
                for (int i = 0; i < index; i++) {
                    if (arrEmp[i].getEmployeeId().equals(this.employeeId)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) break;
                else System.out.println("Mã nhân viên đã tồn tại!");
            } else {
                System.out.println("Mã phải đúng định dạng Exxxx (x là số)!");
            }
        }

         while (true) {
            System.out.print("Nhập tên nhân viên (6-30 ký tự): ");
            this.employeeName = scanner.nextLine().trim();
            if (this.employeeName.length() >= 6 && this.employeeName.length() <= 30) {
                break;
            } else {
                System.out.println("Tên phải từ 6 đến 30 ký tự!");
            }
        }

         System.out.println("Chọn vai trò:");
        System.out.println("1. DEV");
        System.out.println("2. TESTER");
        System.out.println("3. PM");
        System.out.println("4. BA");
        while (true) {
            System.out.print("Lựa chọn (1-4): ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": this.role = EmployeeRole.DEV; return;
                case "2": this.role = EmployeeRole.TESTER; return;
                case "3": this.role = EmployeeRole.PM; return;
                case "4": this.role = EmployeeRole.BA; return;
                default: System.out.println("Chọn từ 1-4!");
            }
        }
    }

    public void displayData() {
        System.out.printf("| %-8s | %-25s | %-8s | %,15.0f VNĐ |\n",
                employeeId,
                employeeName.length() > 25 ? employeeName.substring(0, 22) + "..." : employeeName,
                role,
                salary);
    }
}