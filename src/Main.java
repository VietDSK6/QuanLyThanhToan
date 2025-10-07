import domain.*;
import payments.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Product iphone = new ElectronicProduct("E001", "iPhone 15", 24990000,
                "358240051111110", 12);
        Product snack = new FoodProduct("F001", "Snack rong biển", 25000,
                LocalDate.now().plusDays(180));

        Order orderA = new Order("Nguyễn Văn A");
        orderA.addProduct(iphone);
        orderA.addProduct(snack);
        orderA.setPaymentMethod(new CashPayment());
        orderA.checkout();

        Order orderB = new Order("Nguyễn Văn B");
        orderB.addProduct(new ElectronicProduct("E002", "Tai nghe Bluetooth", 499000,
                "358240059999999", 6));
        orderB.setPaymentMethod(new CreditCardPayment("Nguyen Van B", "4111111111111111", "12/27"));
        orderB.checkout();

        Order orderC = new Order("Trần Thị C");
        orderC.addProduct(snack);
        orderC.setPaymentMethod(new MomoPayment("0987654321"));
        orderC.checkout();
    }
}