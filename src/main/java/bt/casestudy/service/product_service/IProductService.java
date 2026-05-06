package bt.casestudy.service.product_service;

import bt.casestudy.model.product_model.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(int id);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(int categoryId);
    List<Product> getProductsByBrand(int brandId);
    List<Product> searchProducts(String name);
    boolean saveProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);
    boolean activateProduct(int id);
    boolean deactivateProduct(int id);
}
