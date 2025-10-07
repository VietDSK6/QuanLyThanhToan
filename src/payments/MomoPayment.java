package payments;

import domain.PaymentMethod;

public class MomoPayment implements PaymentMethod {
    private final String walletId;

    public MomoPayment(String walletId) {
        this.walletId = walletId;
    }

    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + amount
                + ". Thanh toán qua Momo (ví: " + walletId + ") thành công.");
    }
}
