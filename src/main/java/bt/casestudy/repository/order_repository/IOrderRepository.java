package bt.casestudy.repository.order_repository;

import bt.casestudy.model.order_model.Order;

import java.util.List;

public interface IOrderRepository {
    Order findById(int id);
    List<Order> findByUserId(int userId);
    List<Order> findAll();
    List<Order> findByStatus(String status);
    boolean save(Order order);
    boolean update(Order order);
    boolean delete(int id);
    boolean addItem(int orderId, int variantId, String productName, double price, int quantity);
    List<Order.OrderItem> findOrderItems(int orderId);
}
