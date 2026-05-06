package bt.casestudy.controller;

import bt.casestudy.model.product_model.Product;
import bt.casestudy.service.product_service.IProductService;
import bt.casestudy.service.product_service.ProductService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class ProductServlet extends HttpServlet {
    private IProductService productService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                listProducts(request, response);
                break;
            case "detail":
                showProductDetail(request, response);
                break;
            case "category":
                listByCategory(request, response);
                break;
            case "brand":
                listByBrand(request, response);
                break;
            case "search":
                searchProducts(request, response);
                break;
            default:
                listProducts(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Product> products = productService.getAllProducts();
        request.setAttribute("products", products);
        request.setAttribute("pageTitle", "Danh Sách Sản Phẩm");
        request.setAttribute("page", "product/products-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }

    private void showProductDetail(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("id"));
        Product product = productService.getProductById(productId);
        
        if (product != null) {
            request.setAttribute("product", product);
            request.setAttribute("pageTitle", "Chi Tiết Sản Phẩm");
            request.setAttribute("page", "product/product-detail-content");
            request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/product?action=list");
        }
    }

    private void listByCategory(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        List<Product> products = productService.getProductsByCategory(categoryId);
        
        request.setAttribute("products", products);
        request.setAttribute("pageTitle", "Sản Phẩm Theo Danh Mục");
        request.setAttribute("page", "product/products-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }

    private void listByBrand(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int brandId = Integer.parseInt(request.getParameter("brandId"));
        List<Product> products = productService.getProductsByBrand(brandId);
        
        request.setAttribute("products", products);
        request.setAttribute("pageTitle", "Sản Phẩm Theo Thương Hiệu");
        request.setAttribute("page", "product/products-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }

    private void searchProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<Product> products = productService.searchProducts(keyword);
        
        request.setAttribute("products", products);
        request.setAttribute("keyword", keyword);
        request.setAttribute("pageTitle", "K\u1ebft Qu\u1ea3 T\u00ecm Ki\u1ebfm: " + keyword);
        request.setAttribute("page", "product/products-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }
}
