package bt.casestudy.model.order_model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private int userId;
    private double total;
    private String status; // PENDING, DONE, CANCEL
    private String address;
    private String phone;
    private LocalDateTime createdAt;
    private List<OrderItem> items;

    // OrderItem inner class
    public static class OrderItem {
        private int id;
        private int orderId;
        private int variantId;
        private String productName;
        private double price;
        private int quantity;

        public OrderItem() {}

        public OrderItem(int id, int orderId, int variantId, String productName, double price, int quantity) {
            this.id = id;
            this.orderId = orderId;
            this.variantId = variantId;
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        // Getters & Setters
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public int getOrderId() {
            return orderId;
        }

        public void setOrderId(int orderId) {
            this.orderId = orderId;
        }

        public int getVariantId() {
            return variantId;
        }

        public void setVariantId(int variantId) {
            this.variantId = variantId;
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

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    // Constructors
    public Order() {
        this.items = new ArrayList<>();
    }

    public Order(int id, int userId, double total, String status, String address, String phone, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.total = total;
        this.status = status;
        this.address = address;
        this.phone = phone;
        this.createdAt = createdAt;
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

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }
}
