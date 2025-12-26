package Kha2.ra.presentation;

import Kha2.ra.payment.*;

import java.util.Scanner;

public class PaymentSystemTest {
    private static final int MAX_PAYMENTS = 100;
    private static Payment[] payments = new Payment[MAX_PAYMENTS];
    private static int paymentCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Thêm dữ liệu mẫu để test
        payments[paymentCount++] = new CashPayment(550000);
        payments[paymentCount++] = new CreditCardPayment(1250000);
        payments[paymentCount++] = new EWalletPayment(890000);
        payments[paymentCount++] = new CashPayment(200000);
        payments[paymentCount++] = new CreditCardPayment(3200000);

        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║         HỆ THỐNG THANH TOÁN WEBSITE         ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║ 1. Thực hiện thanh toán tất cả đơn hàng     ║");
            System.out.println("║ 2. Thực hiện hoàn tiền (nếu hỗ trợ)         ║");
            System.out.println("║ 3. Thêm đơn hàng thanh toán mới             ║");
            System.out.println("║ 4. Hiển thị danh sách đơn hàng              ║");
            System.out.println("║ 5. Thoát                                    ║");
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
                case 1: processAllPayments(); break;
                case 2: processAllRefunds(); break;
                case 3: addNewPayment(); break;
                case 4: displayAllPayments(); break;
                case 5:
                    System.out.println("Cảm ơn quý khách đã sử dụng hệ thống!");
                    return;
                default:
                    System.out.println("Vui lòng chọn từ 1-5!");
            }
        }
    }

    private static void processAllPayments() {
        if (paymentCount == 0) {
            System.out.println("Chưa có đơn hàng nào để thanh toán!");
            return;
        }

        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("         THỰC HIỆN THANH TOÁN ĐƠN HÀNG         ");
        System.out.println("════════════════════════════════════════════════\n");

        for (int i = 0; i < paymentCount; i++) {
            System.out.println(">>> ĐƠN HÀNG " + (i + 1) + " - " + payments[i].getClass().getSimpleName());
            payments[i].pay();
        }
    }

    private static void processAllRefunds() {
        if (paymentCount == 0) {
            System.out.println("Chưa có đơn hàng nào!");
            return;
        }

        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("           THỰC HIỆN HOÀN TIỀN ĐƠN HÀNG          ");
        System.out.println("════════════════════════════════════════════════\n");

        boolean hasRefund = false;
        for (int i = 0; i < paymentCount; i++) {
            if (payments[i] instanceof Refundable) {
                hasRefund = true;
                System.out.println(">>> HOÀN TIỀN ĐƠN HÀNG " + (i + 1) + " - " + payments[i].getClass().getSimpleName());
                ((Refundable) payments[i]).refund();
            }
        }

        if (!hasRefund) {
            System.out.println("Không có đơn hàng nào hỗ trợ hoàn tiền (chỉ thanh toán tiền mặt).");
        }
    }

    private static void addNewPayment() {
        if (paymentCount >= MAX_PAYMENTS) {
            System.out.println("Hệ thống đã đầy đơn hàng!");
            return;
        }

        System.out.print("Nhập số tiền thanh toán (VNĐ): ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
            if (amount <= 0) {
                System.out.println("Số tiền phải > 0!");
                return;
            }
        } catch (Exception e) {
            System.out.println("Số tiền không hợp lệ!");
            return;
        }

        System.out.println("\nChọn phương thức thanh toán:");
        System.out.println("1. Tiền mặt (không hoàn tiền)");
        System.out.println("2. Thẻ tín dụng (có hoàn tiền)");
        System.out.println("3. Ví điện tử (có hoàn tiền)");
        System.out.print("Lựa chọn: ");
        int type = Integer.parseInt(scanner.nextLine());

        Payment newPayment = null;
        switch (type) {
            case 1: newPayment = new CashPayment(amount); break;
            case 2: newPayment = new CreditCardPayment(amount); break;
            case 3: newPayment = new EWalletPayment(amount); break;
            default:
                System.out.println("Phương thức không hợp lệ!");
                return;
        }

        payments[paymentCount++] = newPayment;
        System.out.println("Thêm đơn hàng thanh toán thành công!\n");
    }

    private static void displayAllPayments() {
        if (paymentCount == 0) {
            System.out.println("Chưa có đơn hàng nào!");
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                 DANH SÁCH ĐƠN HÀNG THANH TOÁN           ║");
        System.out.println("╠══════╦══════════════════════╦═════════════════╦════════════╣");
        System.out.println("║ STT  ║   PHƯƠNG THỨC       ║    SỐ TIỀN      ║  HOÀN TIỀN ║");
        System.out.println("╠══════╬══════════════════════╬═════════════════╬════════════╣");

        for (int i = 0; i < paymentCount; i++) {
            String method = payments[i].getClass().getSimpleName();
            String refundable = (payments[i] instanceof Refundable) ? "Có" : "Không";
            System.out.printf("║ %4d ║ %-20s ║ %,15.0f ║ %-10s ║\n",
                    i + 1, method, payments[i].getAmount(), refundable);
        }

        System.out.println("╚══════╩══════════════════════╩═════════════════╩════════════╝");
    }
}