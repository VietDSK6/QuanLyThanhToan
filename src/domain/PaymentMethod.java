package domain;

public interface PaymentMethod {
    void pay(double amount, String customerName);
}
