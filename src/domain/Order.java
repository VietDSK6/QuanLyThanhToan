package domain;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String customerName;
    private final List<Product> items = new ArrayList<>();
    private PaymentMethod payment;

    public Order(String customerName) {
        if (customerName == null || customerName.isEmpty())
            throw new IllegalArgumentException("customerName trống");
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Product> getItems() {
        return items;
    }

    public void addProduct(Product p) {
        if (p == null) throw new IllegalArgumentException("product null");
        items.add(p);
    }

    public void removeProduct(Product p) {
        items.remove(p);
    }

    public void setPaymentMethod(PaymentMethod pm) {
        this.payment = pm;
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    public void checkout() {
        if (payment == null) throw new IllegalStateException("Chưa chọn phương thức thanh toán");
        double total = calculateTotal();
        payment.pay(total, customerName);
    }
}
