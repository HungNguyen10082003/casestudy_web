package bt.casestudy.controller;

import bt.casestudy.model.cart_model.Cart;
import bt.casestudy.service.cart_service.ICartService;
import bt.casestudy.service.cart_service.CartService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class CartServlet extends HttpServlet {
    private ICartService cartService;

    @Override
    public void init() throws ServletException {
        super.init();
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
            action = "view";
        }

        switch (action) {
            case "view":
            case "list":
                viewCart(request, response, userId);
                break;
            case "remove":
                removeFromCart(request, response, userId);
                break;
            case "clear":
                clearCart(request, response, userId);
                break;
            case "checkout":
                checkout(request, response, userId);
                break;
            default:
                viewCart(request, response, userId);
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
            case "add":
                addToCart(request, response, userId);
                break;
            case "update":
                updateQuantity(request, response, userId);
                break;
            default:
                doGet(request, response);
        }
    }

    private void viewCart(HttpServletRequest request, HttpServletResponse response, int userId) throws ServletException, IOException {
        Cart cart = cartService.getCartByUserId(userId);
        request.setAttribute("cart", cart);
        request.setAttribute("pageTitle", "Giỏ Hàng");
        request.setAttribute("page", "cart/cart-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }

    private void addToCart(HttpServletRequest request, HttpServletResponse response, int userId) throws IOException {
        int variantId = Integer.parseInt(request.getParameter("variantId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        String productName = request.getParameter("productName");
        double price = Double.parseDouble(request.getParameter("price"));
        String ram = request.getParameter("ram");
        String storage = request.getParameter("storage");

        Cart cart = cartService.getCartByUserId(userId);
        if (cart != null) {
            cartService.addToCart(cart.getId(), variantId, quantity, productName, price, ram, storage);
        }

        response.sendRedirect(request.getContextPath() + "/cart?action=list");
    }

    private void removeFromCart(HttpServletRequest request, HttpServletResponse response, int userId) throws IOException {
        int variantId = Integer.parseInt(request.getParameter("variantId"));
        
        Cart cart = cartService.getCartByUserId(userId);
        if (cart != null) {
            cartService.removeFromCart(cart.getId(), variantId);
        }

        response.sendRedirect(request.getContextPath() + "/cart?action=list");
    }

    private void updateQuantity(HttpServletRequest request, HttpServletResponse response, int userId) throws IOException {
        int variantId = Integer.parseInt(request.getParameter("variantId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        Cart cart = cartService.getCartByUserId(userId);
        if (cart != null) {
            cartService.updateCartItemQuantity(cart.getId(), variantId, quantity);
        }

        response.sendRedirect(request.getContextPath() + "/cart?action=list");
    }

    private void clearCart(HttpServletRequest request, HttpServletResponse response, int userId) throws IOException {
        Cart cart = cartService.getCartByUserId(userId);
        if (cart != null) {
            cartService.clearCart(cart.getId());
        }

        response.sendRedirect(request.getContextPath() + "/cart?action=list");
    }

    private void checkout(HttpServletRequest request, HttpServletResponse response, int userId) throws ServletException, IOException {
        Cart cart = cartService.getCartByUserId(userId);
        request.setAttribute("cart", cart);
        request.setAttribute("pageTitle", "Thanh Toán");
        request.setAttribute("page", "cart/checkout-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }
}
