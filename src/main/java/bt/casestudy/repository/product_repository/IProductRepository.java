package bt.casestudy.repository.product_repository;

import bt.casestudy.model.product_model.Product;

import java.util.List;

public interface IProductRepository {
    Product findById(int id);
    List<Product> findAll();
    List<Product> findByCategoryId(int categoryId);
    List<Product> findByBrandId(int brandId);
    List<Product> findByStatus(String status);
    List<Product> findByName(String name);
    boolean save(Product product);
    boolean update(Product product);
    boolean delete(int id);
}
