package vending;

public class Snack {
    private final String name;
    private final int priceInCents;
    private int quantity;

    public Snack(String name, int priceInCents, int quantity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Snack name is required.");
        }
        if (priceInCents <= 0 || quantity < 0) {
            throw new IllegalArgumentException("Price must be positive and quantity cannot be negative.");
        }
        this.name = name;
        this.priceInCents = priceInCents;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getPriceInCents() {
        return priceInCents;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public void removeOne() {
        if (!isAvailable()) {
            throw new IllegalStateException(name + " is sold out.");
        }
        quantity--;
    }
}
