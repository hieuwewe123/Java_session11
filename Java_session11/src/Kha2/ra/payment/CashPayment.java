package Kha2.ra.payment;

public class CashPayment extends Payment {

    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng TIỀN MẶT thành công!");
        printAmount();
        System.out.println("Khách hàng nhận tiền thừa (nếu có).\n");
    }
}