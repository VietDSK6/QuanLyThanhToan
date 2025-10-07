package domain;

public class ElectronicProduct extends Product {
    private final String imei;
    private final int warrantyPeriodMonths;

    public ElectronicProduct(String id, String name, double price, String imei, int warrantyPeriodMonths) {
        super(id, name, price);
        if (imei == null || imei.isEmpty()) throw new IllegalArgumentException("IMEI trống");
        if (warrantyPeriodMonths < 0) throw new IllegalArgumentException("Bảo hành âm");
        this.imei = imei;
        this.warrantyPeriodMonths = warrantyPeriodMonths;
    }

    public String getImei() {
        return imei;
    }
    public int getWarrantyPeriodMonths() {
        return warrantyPeriodMonths;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | IMEI: " + imei + " | BH: " + warrantyPeriodMonths + "m";
    }
}
