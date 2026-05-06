package bt.casestudy.model.cart_model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private int id;
    private int userId;
    private List<CartItem> items;

    // CartItem inner class
    public static class CartItem {
        private int variantId;
        private int quantity;
        private String productName;
        private double price;
        private String ram;
        private String storage;

        public CartItem() {}

        public CartItem(int variantId, int quantity, String productName, double price, String ram, String storage) {
            this.variantId = variantId;
            this.quantity = quantity;
            this.productName = productName;
            this.price = price;
            this.ram = ram;
            this.storage = storage;
        }

        // Getters & Setters
        public int getVariantId() {
            return variantId;
        }

        public void setVariantId(int variantId) {
            this.variantId = variantId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getRam() {
            return ram;
        }

        public void setRam(String ram) {
            this.ram = ram;
        }

        public String getStorage() {
            return storage;
        }

        public void setStorage(String storage) {
            this.storage = storage;
        }
    }

    // Constructors
    public Cart() {
        this.items = new ArrayList<>();
    }

    public Cart(int id, int userId) {
        this.id = id;
        this.userId = userId;
        this.items = new ArrayList<>();
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public void addItem(CartItem item) {
        this.items.add(item);
    }

    public void removeItem(int variantId) {
        this.items.removeIf(item -> item.getVariantId() == variantId);
    }

    public double getTotalPrice() {
        return this.items.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
    }
}
