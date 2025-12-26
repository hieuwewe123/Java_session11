package XuatSac2.ra.entity;

import java.util.Scanner;

public class InvoiceDetail {
    private Product product;
    private int quantity;
    private double subTotal;

    public InvoiceDetail() {}

    public InvoiceDetail(Product product, int quantity, double subTotal) {
        this.product = product;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }

     public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getSubTotal() { return subTotal; }
    public void setSubTotal(double subTotal) { this.subTotal = subTotal; }

    public void inputData(Scanner scanner, Product[] arrProd, int prodIndex) {
        System.out.println("=== DANH SÁCH SẢN PHẨM CÓ SẴN ===");
        for (int i = 0; i < prodIndex; i++) {
            if (arrProd[i].getStatus() == ProductStatus.AVAILABLE) {
                arrProd[i].displayData();
            }
        }

         while (true) {
            System.out.print("Nhập mã sản phẩm: ");
            String prodId = scanner.nextLine();
            boolean found = false;
            for (int i = 0; i < prodIndex; i++) {
                if (arrProd[i].getProductId().equals(prodId) && arrProd[i].getStatus() == ProductStatus.AVAILABLE) {
                    this.product = arrProd[i];
                    found = true;
                    break;
                }
            }
            if (found) break;
            else System.out.println("Sản phẩm không tồn tại hoặc hết hàng!");
        }

         while (true) {
            System.out.print("Nhập số lượng (>0): ");
            try {
                this.quantity = Integer.parseInt(scanner.nextLine());
                if (this.quantity > 0) {
                    this.subTotal = this.product.getPrice() * this.quantity;
                    break;
                } else {
                    System.out.println("Số lượng phải > 0!");
                }
            } catch (Exception e) {
                System.out.println("Số lượng phải là số nguyên!");
            }
        }
    }

    public void displayData(int stt) {
        System.out.printf("  %d. %-6s | %-25s | %4d | %10.0f VNĐ\n",
                stt,
                product.getProductId(),
                product.getProductName().length() > 25 ? product.getProductName().substring(0, 22) + "..." : product.getProductName(),
                quantity, subTotal);
    }
}