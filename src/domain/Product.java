package domain;

public abstract class Product {
    private final String id;
    private final String name;
    private final double price;

    protected Product(String id, String name, double price) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("id trống");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("name trống");
        if (price < 0) throw new IllegalArgumentException("price âm");
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }

    public String getInfo() {
        return String.format("%s[%s] - %.0f", getName(), getId(), getPrice());
    }
}
