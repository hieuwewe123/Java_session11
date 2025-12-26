package XuatSac2.ra.entity;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private ProductStatus status;

    public Product() {}

    public Product(String productId, String productName, double price, ProductStatus status) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.status = status;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }

    public void inputData(Scanner scanner, Product[] arrProd, int index) {
        while (true) {
            System.out.print("Nhập mã sản phẩm (C/S/A + 3 số): ");
            this.productId = scanner.nextLine();
            if (Pattern.matches("^[CSA][0-9]{3}$", productId)) {
                boolean isDuplicate = false;
                for (int i = 0; i < index; i++) {
                    if (arrProd[i].getProductId().equals(productId)) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (!isDuplicate) break;
                else System.out.println("Mã sản phẩm đã tồn tại!");
            } else {
                System.out.println("Mã sai định dạng! Vd: C001, S123, A456");
            }
        }

        while (true) {
            System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
            this.productName = scanner.nextLine();
            if (this.productName.length() >= 10 && this.productName.length() <= 50) {
                boolean isDuplicate = false;
                for (int i = 0; i < index; i++) {
                    if (arrProd[i].getProductName().equalsIgnoreCase(this.productName)) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (!isDuplicate) break;
                else System.out.println("Tên sản phẩm đã tồn tại!");
            } else {
                System.out.println("Tên phải từ 10-50 ký tự!");
            }
        }

        while (true) {
            System.out.print("Nhập giá bán (>0): ");
            try {
                this.price = Double.parseDouble(scanner.nextLine());
                if (this.price > 0) break;
                else System.out.println("Giá phải > 0!");
            } catch (Exception e) {
                System.out.println("Giá phải là số thực!");
            }
        }

        System.out.println("Chọn trạng thái:");
        System.out.println("1. AVAILABLE");
        System.out.println("2. OUT_OF_STOCK");
        System.out.println("3. STOP_SELLING");
        int choice;
        while (true) {
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: this.status = ProductStatus.AVAILABLE; break;
                    case 2: this.status = ProductStatus.OUT_OF_STOCK; break;
                    case 3: this.status = ProductStatus.STOP_SELLING; break;
                    default: System.out.print("Chọn 1-3: "); continue;
                }
                break;
            } catch (Exception e) {
                System.out.print("Nhập số: ");
            }
        }
    }

    public void displayData() {
        System.out.printf("| %-6s | %-25s | %10.0f VNĐ | %-12s |\n",
                productId, productName.length() > 25 ? productName.substring(0, 22) + "..." : productName,
                price, status);
    }
}