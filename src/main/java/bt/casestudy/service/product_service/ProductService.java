package bt.casestudy.service.product_service;

import bt.casestudy.model.product_model.Product;
import bt.casestudy.repository.product_repository.IProductRepository;
import bt.casestudy.repository.product_repository.ProductRepository;

import java.util.List;

public class ProductService implements IProductService {
    private IProductRepository productRepository;

    public ProductService() {
        this.productRepository = new ProductRepository();
    }

    @Override
    public Product getProductById(int id) {
        if (id <= 0) {
            return null;
        }
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(int categoryId) {
        if (categoryId <= 0) {
            return List.of();
        }
        return productRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<Product> getProductsByBrand(int brandId) {
        if (brandId <= 0) {
            return List.of();
        }
        return productRepository.findByBrandId(brandId);
    }

    @Override
    public List<Product> searchProducts(String name) {
        if (name == null || name.isEmpty()) {
            return List.of();
        }
        return productRepository.findByName(name);
    }

    @Override
    public boolean saveProduct(Product product) {
        if (product == null || product.getName() == null || product.getName().isEmpty()) {
            return false;
        }
        product.setStatus("ACTIVE");
        return productRepository.save(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        if (product == null || product.getId() <= 0) {
            return false;
        }
        return productRepository.update(product);
    }

    @Override
    public boolean deleteProduct(int id) {
        if (id <= 0) {
            return false;
        }
        return productRepository.delete(id);
    }

    @Override
    public boolean activateProduct(int id) {
        Product product = getProductById(id);
        if (product == null) {
            return false;
        }
        product.setStatus("ACTIVE");
        return updateProduct(product);
    }

    @Override
    public boolean deactivateProduct(int id) {
        Product product = getProductById(id);
        if (product == null) {
            return false;
        }
        product.setStatus("INACTIVE");
        return updateProduct(product);
    }
}
