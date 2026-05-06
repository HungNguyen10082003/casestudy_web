package bt.casestudy.service.cart_service;

import bt.casestudy.model.cart_model.Cart;
import bt.casestudy.repository.cart_repository.ICartRepository;
import bt.casestudy.repository.cart_repository.CartRepository;

public class CartService implements ICartService {
    private ICartRepository cartRepository;

    public CartService() {
        this.cartRepository = new CartRepository();
    }

    @Override
    public Cart getCartByUserId(int userId) {
        if (userId <= 0) {
            return null;
        }
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            // Auto-create cart if not exists
            cart = new Cart();
            cart.setUserId(userId);
            if (cartRepository.save(cart)) {
                cart = cartRepository.findByUserId(userId);
            }
        }
        return cart;
    }

    @Override
    public boolean createCart(int userId) {
        if (userId <= 0) {
            return false;
        }
        Cart cart = new Cart();
        cart.setUserId(userId);
        return cartRepository.save(cart);
    }

    @Override
    public boolean addToCart(int cartId, int variantId, int quantity, String productName, double price, String ram, String storage) {
        if (cartId <= 0 || variantId <= 0 || quantity <= 0) {
            return false;
        }
        return cartRepository.addItem(cartId, variantId, quantity, productName, price, ram, storage);
    }

    @Override
    public boolean removeFromCart(int cartId, int variantId) {
        if (cartId <= 0 || variantId <= 0) {
            return false;
        }
        return cartRepository.removeItem(cartId, variantId);
    }

    @Override
    public boolean updateCartItemQuantity(int cartId, int variantId, int quantity) {
        if (cartId <= 0 || variantId <= 0) {
            return false;
        }
        return cartRepository.updateItemQuantity(cartId, variantId, quantity);
    }

    @Override
    public boolean clearCart(int cartId) {
        if (cartId <= 0) {
            return false;
        }
        return cartRepository.clearCart(cartId);
    }

    @Override
    public double getCartTotal(int cartId) {
        Cart cart = cartRepository.findByUserId(cartId); // Note: This method takes userId, adjust if needed
        if (cart == null) {
            return 0.0;
        }
        return cart.getTotalPrice();
    }
}
