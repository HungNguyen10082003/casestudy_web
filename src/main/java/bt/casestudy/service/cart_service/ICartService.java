package bt.casestudy.service.cart_service;

import bt.casestudy.model.cart_model.Cart;

public interface ICartService {
    Cart getCartByUserId(int userId);
    boolean createCart(int userId);
    boolean addToCart(int cartId, int variantId, int quantity, String productName, double price, String ram, String storage);
    boolean removeFromCart(int cartId, int variantId);
    boolean updateCartItemQuantity(int cartId, int variantId, int quantity);
    boolean clearCart(int cartId);
    double getCartTotal(int cartId);
}
