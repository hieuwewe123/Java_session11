package Kha2.ra.payment;

public class EWalletPayment extends Payment implements Refundable {

    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng VÍ ĐIỆN TỬ (Momo, ZaloPay, v.v.)...");
        System.out.println("Quét mã QR hoặc nhập mã giao dịch...");
        System.out.println("Thanh toán VÍ ĐIỆN TỬ thành công!\n");
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền về VÍ ĐIỆN TỬ thành công!");
        System.out.printf("Số tiền hoàn: %,15.0f VNĐ\n\n", amount);
    }
}