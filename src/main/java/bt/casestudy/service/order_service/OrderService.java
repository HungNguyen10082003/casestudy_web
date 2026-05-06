package bt.casestudy.service.order_service;

import bt.casestudy.model.order_model.Order;
import bt.casestudy.repository.order_repository.IOrderRepository;
import bt.casestudy.repository.order_repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;

public class OrderService implements IOrderService {
    private IOrderRepository orderRepository;

    public OrderService() {
        this.orderRepository = new OrderRepository();
    }

    @Override
    public Order getOrderById(int id) {
        if (id <= 0) {
            return null;
        }
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {
        if (userId <= 0) {
            return List.of();
        }
        return orderRepository.findByUserId(userId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getOrdersByStatus(String status) {
        if (status == null || status.isEmpty()) {
            return List.of();
        }
        return orderRepository.findByStatus(status);
    }

    @Override
    public boolean createOrder(Order order) {
        if (order == null || order.getUserId() <= 0 || order.getTotal() < 0) {
            return false;
        }
        
        if (order.getCreatedAt() == null) {
            order.setCreatedAt(LocalDateTime.now());
        }
        
        if (order.getStatus() == null) {
            order.setStatus("PENDING");
        }
        
        return orderRepository.save(order);
    }

    @Override
    public boolean updateOrderStatus(int orderId, String status) {
        if (orderId <= 0 || status == null || status.isEmpty()) {
            return false;
        }
        
        Order order = getOrderById(orderId);
        if (order == null) {
            return false;
        }
        
        order.setStatus(status);
        return orderRepository.update(order);
    }

    @Override
    public boolean cancelOrder(int orderId) {
        return updateOrderStatus(orderId, "CANCEL");
    }

    @Override
    public boolean completeOrder(int orderId) {
        return updateOrderStatus(orderId, "DONE");
    }

    @Override
    public boolean deleteOrder(int id) {
        if (id <= 0) {
            return false;
        }
        return orderRepository.delete(id);
    }
}
