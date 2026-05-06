package bt.casestudy.controller;

import bt.casestudy.model.order_model.Order;
import bt.casestudy.model.cart_model.Cart;
import bt.casestudy.service.order_service.IOrderService;
import bt.casestudy.service.order_service.OrderService;
import bt.casestudy.service.cart_service.ICartService;
import bt.casestudy.service.cart_service.CartService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class OrderServlet extends HttpServlet {
    private IOrderService orderService;
    private ICartService cartService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.orderService = new OrderService();
        this.cartService = new CartService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/user?action=login");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                listOrders(request, response, userId);
                break;
            case "detail":
                showOrderDetail(request, response, userId);
                break;
            default:
                listOrders(request, response, userId);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/user?action=login");
            return;
        }

        String action = request.getParameter("action");

        switch (action) {
            case "create":
                createOrder(request, response, userId);
                break;
            case "cancel":
                cancelOrder(request, response);
                break;
            default:
                doGet(request, response);
        }
    }

    private void listOrders(HttpServletRequest request, HttpServletResponse response, int userId) throws ServletException, IOException {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        request.setAttribute("orders", orders);
        request.setAttribute("pageTitle", "Đơn Hàng Của Tôi");
        request.setAttribute("page", "order/order-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }

    private void showOrderDetail(HttpServletRequest request, HttpServletResponse response, int userId) throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("id"));
        Order order = orderService.getOrderById(orderId);

        if (order != null && order.getUserId() == userId) {
            request.setAttribute("order", order);
            request.setAttribute("pageTitle", "Chi Tiết Đơn Hàng");
            request.setAttribute("page", "order/order-detail-content");
            request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/order?action=list");
        }
    }

    private void createOrder(HttpServletRequest request, HttpServletResponse response, int userId) throws IOException {
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");

        Cart cart = cartService.getCartByUserId(userId);
        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart?action=view");
            return;
        }

        double total = cart.getTotalPrice();
        Order order = new Order();
        order.setUserId(userId);
        order.setTotal(total);
        order.setAddress(address);
        order.setPhone(phone);
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());

        if (orderService.createOrder(order)) {
            // Clear cart after order
            cartService.clearCart(cart.getId());
            response.sendRedirect(request.getContextPath() + "/order?action=list");
        } else {
            response.sendRedirect(request.getContextPath() + "/cart?action=checkout");
        }
    }

    private void cancelOrder(HttpServletRequest request, HttpServletResponse response, int userId) throws IOException {
        int orderId = Integer.parseInt(request.getParameter("id"));
        Order order = orderService.getOrderById(orderId);

        if (order != null && order.getUserId() == userId) {
            orderService.cancelOrder(orderId);
        }

        response.sendRedirect(request.getContextPath() + "/order?action=list");
    }

    private void cancelOrder(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId != null) {
            cancelOrder(request, response, userId);
        }
    }
}
