package domain;

import java.time.LocalDate;

public class FoodProduct extends Product {
    private final LocalDate expiryDate;

    public FoodProduct(String id, String name, double price, LocalDate expiryDate) {
        super(id, name, price);
        if (expiryDate == null) throw new IllegalArgumentException("expiryDate null");
        this.expiryDate = expiryDate;
    }

    public LocalDate getExpiryDate() { return expiryDate; }

    public boolean isExpired(LocalDate on) {
        if (on == null) on = LocalDate.now();
        return !expiryDate.isAfter(on);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | HSD: " + expiryDate;
    }
}
