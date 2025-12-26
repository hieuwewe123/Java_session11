package XuatSac2.ra.entity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Invoice {
    private String invoiceId;
    private String customerName;
    private Date invoiceDate;
    private InvoiceDetail[] invoiceDetails;
    private int detailCount;
    private double totalAmount;
    private static final int MAX_DETAILS = 10;

    public Invoice() {
        invoiceDetails = new InvoiceDetail[MAX_DETAILS];
        detailCount = 0;
    }

    public Invoice(String invoiceId, String customerName, Date invoiceDate, InvoiceDetail[] invoiceDetails, int detailCount, double totalAmount) {
        this.invoiceId = invoiceId;
        this.customerName = customerName;
        this.invoiceDate = invoiceDate;
        this.invoiceDetails = invoiceDetails;
        this.detailCount = detailCount;
        this.totalAmount = totalAmount;
    }

     public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Date getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(Date invoiceDate) { this.invoiceDate = invoiceDate; }
    public InvoiceDetail[] getInvoiceDetails() { return invoiceDetails; }
    public int getDetailCount() { return detailCount; }
    public void setDetailCount(int detailCount) { this.detailCount = detailCount; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public void inputData(Scanner scanner, Product[] arrProd, int prodIndex) {
         while (true) {
            System.out.print("Nhập mã hóa đơn (HD + 4 số): ");
            this.invoiceId = scanner.nextLine();
            if (java.util.regex.Pattern.matches("^HD[0-9]{4}$", invoiceId)) {
                break;
            } else {
                System.out.println("Mã sai định dạng! Vd: HD0001");
            }
        }

         System.out.print("Nhập tên khách hàng: ");
        this.customerName = scanner.nextLine();

         SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        while (true) {
            System.out.print("Nhập ngày hóa đơn (dd/MM/yyyy): ");
            try {
                this.invoiceDate = sdf.parse(scanner.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Định dạng ngày sai! Vd: 26/12/2025");
            }
        }

         System.out.print("Nhập số lượng sản phẩm: ");
        this.detailCount = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < this.detailCount; i++) {
            System.out.println("\n--- CHI TIẾT SẢN PHẨM " + (i + 1) + " ---");
            invoiceDetails[i] = new InvoiceDetail();
            invoiceDetails[i].inputData(scanner, arrProd, prodIndex);
        }

        calculateTotalAmount();
    }

    public void calculateTotalAmount() {
        totalAmount = 0;
        for (int i = 0; i < detailCount; i++) {
            totalAmount += invoiceDetails[i].getSubTotal();
        }
    }

    public void displayData() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════╗");
        System.out.printf("║ HÓA ĐƠN: %-6s | KH: %-20s | NGÀY: %10s ║\n", invoiceId, customerName, sdf.format(invoiceDate));
        System.out.println("╠══════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ STT | MÃ SP    | TÊN SP                     | SL  | THÀNH TIỀN     ║");
        System.out.println("╠═════╪══════════╪═════════════════════════════╪═════╪════════════════╣");
        for (int i = 0; i < detailCount; i++) {
            invoiceDetails[i].displayData(i + 1);
        }
        System.out.println("╠═════╪══════════╪═════════════════════════════╪═════╪════════════════╣");
        System.out.printf("║                       TỔNG TIỀN: %20.0f VNĐ                             ║\n", totalAmount);
        System.out.println("╚══════════════════════════════════════════════════════════════════════╝");
    }
}