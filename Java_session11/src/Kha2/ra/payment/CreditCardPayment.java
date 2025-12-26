package Kha2.ra.payment;

public class CreditCardPayment extends Payment implements Refundable {

    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng THẺ TÍN DỤNG đang xử lý...");
        System.out.println("Kiểm tra số dư thẻ... Xác thực OTP...");
        System.out.println("Thanh toán THẺ TÍN DỤNG thành công!\n");
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền vào THẺ TÍN DỤNG thành công!");
        System.out.printf("Số tiền hoàn: %,15.0f VNĐ\n\n", amount);
    }
}