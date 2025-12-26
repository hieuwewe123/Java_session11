package Kha2.ra.payment;

public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

     public abstract void pay();

     public void printAmount() {
        System.out.printf("Số tiền thanh toán: %,15.0f VNĐ\n", amount);
    }
}