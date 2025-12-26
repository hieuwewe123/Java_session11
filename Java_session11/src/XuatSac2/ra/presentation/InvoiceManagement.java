package XuatSac2.ra.presentation;

import XuatSac2.ra.entity.Invoice;
import XuatSac2.ra.entity.Product;
import XuatSac2.ra.entity.ProductStatus;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class InvoiceManagement {
    private static final int MAX_PRODUCTS = 100;
    private static final int MAX_INVOICES = 50;
    private static Product[] products = new Product[MAX_PRODUCTS];
    private static int prodIndex = 0;
    private static Invoice[] invoices = new Invoice[MAX_INVOICES];
    private static int invIndex = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║    QUẢN LÝ HÓA ĐƠN & DOANH THU      ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Quản lý sản phẩm                 ║");
            System.out.println("║ 2. Quản lý hóa đơn                  ║");
            System.out.println("║ 3. Thống kê doanh thu               ║");
            System.out.println("║ 4. Thoát                            ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Chọn chức năng: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1: productMenu(); break;
                case 2: invoiceMenu(); break;
                case 3: revenueMenu(); break;
                case 4: System.out.println("Tạm biệt!"); return;
                default: System.out.println("Chọn 1-4!");
            }
        }
    }

    private static void productMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════╗");
            System.out.println("║   QUẢN LÝ SẢN PHẨM  ║");
            System.out.println("╠══════════════════════╣");
            System.out.println("║ 1. Thêm sản phẩm    ║");
            System.out.println("║ 2. Hiển thị SP      ║");
            System.out.println("║ 3. Cập nhật SP      ║");
            System.out.println("║ 4. Tìm kiếm SP      ║");
            System.out.println("║ 5. Thoát            ║");
            System.out.println("╚══════════════════════╝");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: addProduct(); break;
                case 2: displayProducts(); break;
                case 3: updateProduct(); break;
                case 4: searchProduct(); break;
                case 5: return;
                default: System.out.println("Chọn 1-5!");
            }
        }
    }

    private static void addProduct() {
        if (prodIndex >= MAX_PRODUCTS) {
            System.out.println("Danh sách sản phẩm đầy!");
            return;
        }
        products[prodIndex] = new Product();
        products[prodIndex].inputData(scanner, products, prodIndex);
        prodIndex++;
        System.out.println("Thêm sản phẩm thành công!");
    }

    private static void displayProducts() {
        System.out.println("\n╔═══════╦═══════════════════════════╦════════════╦══════════════╗");
        System.out.println("║ MÃ SP ║        TÊN SP            ║    GIÁ     ║   TRẠNG THÁI ║");
        System.out.println("╠═══════╬═══════════════════════════╬════════════╬══════════════╣");
        boolean hasData = false;
        for (int i = 0; i < prodIndex; i++) {
            hasData = true;
            products[i].displayData();
        }
        System.out.println("╚═══════╩═══════════════════════════╩════════════╩══════════════╝");
        if (!hasData) System.out.println("Chưa có sản phẩm nào!");
    }

    private static void updateProduct() {
        System.out.print("Nhập mã SP cần cập nhật: ");
        String id = scanner.nextLine();
        for (int i = 0; i < prodIndex; i++) {
            if (products[i].getProductId().equals(id)) {
                System.out.println("Cập nhật thông tin:");
                products[i].inputData(scanner, products, prodIndex);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    private static void searchProduct() {
        System.out.print("Nhập tên/mã SP cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        System.out.println("\nKẾT QUẢ TÌM KIẾM:");
        for (int i = 0; i < prodIndex; i++) {
            if (products[i].getProductId().toLowerCase().contains(keyword) ||
                    products[i].getProductName().toLowerCase().contains(keyword)) {
                products[i].displayData();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy!");
    }

    private static void invoiceMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════╗");
            System.out.println("║   QUẢN LÝ HÓA ĐƠN   ║");
            System.out.println("╠══════════════════════╣");
            System.out.println("║ 1. Tạo HD mới       ║");
            System.out.println("║ 2. Hiển thị HD      ║");
            System.out.println("║ 3. Chi tiết HD      ║");
            System.out.println("║ 4. Thoát            ║");
            System.out.println("╚══════════════════════╝");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: createInvoice(); break;
                case 2: displayInvoices(); break;
                case 3: displayInvoiceDetail(); break;
                case 4: return;
                default: System.out.println("Chọn 1-4!");
            }
        }
    }

    private static void createInvoice() {
        if (prodIndex == 0) {
            System.out.println("Chưa có sản phẩm! Vui lòng thêm sản phẩm trước.");
            return;
        }
        if (invIndex >= MAX_INVOICES) {
            System.out.println("Danh sách hóa đơn đầy!");
            return;
        }

        invoices[invIndex] = new Invoice();
        invoices[invIndex].inputData(scanner, products, prodIndex);
        invIndex++;
        System.out.println("Tạo hóa đơn thành công!");
    }

    private static void displayInvoices() {
        if (invIndex == 0) {
            System.out.println("Chưa có hóa đơn nào!");
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\n╔════════════╦════════════════════╦═══════════════╗");
        System.out.println("║ MÃ HÓA ĐƠN ║   KHÁCH HÀNG      ║   NGÀY        ║");
        System.out.println("╠════════════╬════════════════════╬═══════════════╣");
        for (int i = 0; i < invIndex; i++) {
            System.out.printf("║ %-10s ║ %-18s ║ %11s ║\n",
                    invoices[i].getInvoiceId(),
                    invoices[i].getCustomerName().length() > 18 ?
                            invoices[i].getCustomerName().substring(0, 15) + "..." : invoices[i].getCustomerName(),
                    sdf.format(invoices[i].getInvoiceDate()));
        }
        System.out.println("╚════════════╩════════════════════╩═══════════════╝");
    }

    private static void displayInvoiceDetail() {
        System.out.print("Nhập mã hóa đơn: ");
        String id = scanner.nextLine();
        for (int i = 0; i < invIndex; i++) {
            if (invoices[i].getInvoiceId().equals(id)) {
                invoices[i].displayData();
                return;
            }
        }
        System.out.println("Không tìm thấy hóa đơn!");
    }

    private static void revenueMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════╗");
            System.out.println("║  THỐNG KÊ DOANH THU ║");
            System.out.println("╠══════════════════════╣");
            System.out.println("║ 1. Doanh thu tháng  ║");
            System.out.println("║ 2. Top SP bán chạy  ║");
            System.out.println("║ 3. Thoát            ║");
            System.out.println("╚══════════════════════╝");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: revenueByMonth(); break;
                case 2: topSellingProducts(); break;
                case 3: return;
                default: System.out.println("Chọn 1-3!");
            }
        }
    }

    private static void revenueByMonth() {
        if (invIndex == 0) {
            System.out.println("Chưa có hóa đơn!");
            return;
        }
        System.out.print("Nhập tháng (1-12): ");
        int month = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhập năm: ");
        int year = Integer.parseInt(scanner.nextLine());

        double totalRevenue = 0;
        SimpleDateFormat sdfMonth = new SimpleDateFormat("MM/yyyy");
        for (int i = 0; i < invIndex; i++) {
            String invMonth = sdfMonth.format(invoices[i].getInvoiceDate());
            if (invMonth.equals(String.format("%02d/%d", month, year))) {
                totalRevenue += invoices[i].getTotalAmount();
            }
        }
        System.out.printf("Doanh thu tháng %d/%d: %, .0f VNĐ\n", month, year, totalRevenue);
    }

    private static void topSellingProducts() {
        if (invIndex == 0) {
            System.out.println("Chưa có hóa đơn!");
            return;
        }

        // Đơn giản: thống kê theo số lượng bán
        int[] prodSoldCount = new int[MAX_PRODUCTS];
        for (int i = 0; i < prodIndex; i++) {
            prodSoldCount[i] = 0;
        }

        for (int i = 0; i < invIndex; i++) {
            for (int j = 0; j < invoices[i].getDetailCount(); j++) {
                String prodId = invoices[i].getInvoiceDetails()[j].getProduct().getProductId();
                for (int k = 0; k < prodIndex; k++) {
                    if (products[k].getProductId().equals(prodId)) {
                        prodSoldCount[k] += invoices[i].getInvoiceDetails()[j].getQuantity();
                        break;
                    }
                }
            }
        }

        System.out.println("\nTOP 5 SẢN PHẨM BÁN CHẠY:");
        System.out.println("╔════════════╦════════════╗");
        System.out.println("║ MÃ SP     ║ SỐ LƯỢNG  ║");
        System.out.println("╠════════════╬════════════╣");

        // Bubble sort đơn giản để lấy top 5
        for (int i = 0; i < Math.min(5, prodIndex); i++) {
            int maxIdx = i;
            for (int j = i + 1; j < prodIndex; j++) {
                if (prodSoldCount[j] > prodSoldCount[maxIdx]) {
                    maxIdx = j;
                }
            }
            if (i != maxIdx) {
                int temp = prodSoldCount[maxIdx];
                prodSoldCount[maxIdx] = prodSoldCount[i];
                prodSoldCount[i] = temp;
            }
            if (prodSoldCount[i] > 0) {
                System.out.printf("║ %-10s ║ %10d ║\n", products[i].getProductId(), prodSoldCount[i]);
            }
        }
        System.out.println("╚════════════╩════════════╝");
    }
}