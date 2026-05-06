package bt.casestudy.repository.cart_repository;

import bt.casestudy.model.cart_model.Cart;
import bt.casestudy.ultis.DBConnection;

import java.sql.*;

public class CartRepository implements ICartRepository {

    @Override
    public Cart findByUserId(int userId) {
        String sql = "SELECT * FROM carts WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Cart cart = new Cart(rs.getInt("id"), rs.getInt("user_id"));
                // Load cart items
                loadCartItems(cart);
                return cart;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean save(Cart cart) {
        String sql = "INSERT INTO carts (user_id) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cart.getUserId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Cart cart) {
        // Not typically needed for cart update, but can be used for future expansions
        return true;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM carts WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean addItem(int cartId, int variantId, int quantity, String productName, double price, String ram, String storage) {
        // First check if item already exists
        String checkSql = "SELECT quantity FROM cart_items WHERE cart_id = ? AND variant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, cartId);
            checkStmt.setInt(2, variantId);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                // Update quantity if exists
                int existingQuantity = rs.getInt("quantity");
                return updateItemQuantity(cartId, variantId, existingQuantity + quantity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Insert new item
        String sql = "INSERT INTO cart_items (cart_id, variant_id, quantity) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cartId);
            stmt.setInt(2, variantId);
            stmt.setInt(3, quantity);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean removeItem(int cartId, int variantId) {
        String sql = "DELETE FROM cart_items WHERE cart_id = ? AND variant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cartId);
            stmt.setInt(2, variantId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateItemQuantity(int cartId, int variantId, int quantity) {
        if (quantity <= 0) {
            return removeItem(cartId, variantId);
        }
        
        String sql = "UPDATE cart_items SET quantity = ? WHERE cart_id = ? AND variant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quantity);
            stmt.setInt(2, cartId);
            stmt.setInt(3, variantId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean clearCart(int cartId) {
        String sql = "DELETE FROM cart_items WHERE cart_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cartId);
            return stmt.executeUpdate() >= 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void loadCartItems(Cart cart) {
        String sql = "SELECT ci.*, pv.price, pv.ram, pv.storage, p.name " +
                    "FROM cart_items ci " +
                    "JOIN product_variants pv ON ci.variant_id = pv.id " +
                    "JOIN products p ON pv.product_id = p.id " +
                    "WHERE ci.cart_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cart.getId());
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Cart.CartItem item = new Cart.CartItem(
                    rs.getInt("variant_id"),
                    rs.getInt("quantity"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getString("ram"),
                    rs.getString("storage")
                );
                cart.addItem(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
