package bt.casestudy.service.order_service;

import bt.casestudy.model.order_model.Order;

import java.util.List;

public interface IOrderService {
    Order getOrderById(int id);
    List<Order> getOrdersByUserId(int userId);
    List<Order> getAllOrders();
    List<Order> getOrdersByStatus(String status);
    boolean createOrder(Order order);
    boolean updateOrderStatus(int orderId, String status);
    boolean cancelOrder(int orderId);
    boolean completeOrder(int orderId);
    boolean deleteOrder(int id);
}
