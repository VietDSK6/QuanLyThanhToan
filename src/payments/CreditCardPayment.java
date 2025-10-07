package payments;

import domain.PaymentMethod;

public class CreditCardPayment implements PaymentMethod {
    private final String cardHolder;
    private final String cardNumber;
    private final String expiry;

    public CreditCardPayment(String cardHolder, String cardNumber, String expiry) {
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
        this.expiry = expiry;
    }

    @Override
    public void pay(double amount, String customerName) {
        String masked = cardNumber == null || cardNumber.length() < 4 ? "****" :
                "**** **** **** " + cardNumber.substring(cardNumber.length()-4);
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + amount
                + ". Thanh toán bằng thẻ tín dụng (" + masked + ") thành công.");
    }
}
