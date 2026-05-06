package bt.casestudy.repository.cart_repository;

import bt.casestudy.model.cart_model.Cart;

public interface ICartRepository {
    Cart findByUserId(int userId);
    boolean save(Cart cart);
    boolean update(Cart cart);
    boolean delete(int id);
    boolean addItem(int cartId, int variantId, int quantity, String productName, double price, String ram, String storage);
    boolean removeItem(int cartId, int variantId);
    boolean updateItemQuantity(int cartId, int variantId, int quantity);
    boolean clearCart(int cartId);
}
