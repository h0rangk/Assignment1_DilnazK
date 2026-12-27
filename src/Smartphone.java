public class Smartphone {
    private static int nextId = 1;

    private final int id;
    private String model;
    private double price;
    private int storageGb;
    private boolean inStock;

    public Smartphone(String model, double price, int storageGb) {
        this.id = nextId++;
        setModel(model);
        setPrice(price);
        setStorageGb(storageGb);
        this.inStock = true;
    }

    public Smartphone(String model, double price) {
        this(model, price, 128);
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model cannot be nothing");
        }
        this.model = model.trim();
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0");
        }
        this.price = price;
    }

    public void setStorageGb(int storageGb) {
        if (storageGb <= 0) {
            throw new IllegalArgumentException("Storage must be greater than 0");
        }
        this.storageGb = storageGb;
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.price = this.price * (1 - percent / 100.0);
    }

    public boolean sell() {
        if (!inStock) {
            return false;
        }
        inStock = false;
        return true;
    }

    public void restock() {
        inStock = true;
    }

    @Override
    public String toString() {
        return "Smartphone [ID=" + id + ", model=" + model +
                ", storage=" + storageGb + "GB, price=" + price +
                " KZT, inStock=" + inStock + "]";
    }
}