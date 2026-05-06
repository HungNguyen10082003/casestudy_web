package bt.casestudy.controller;

import bt.casestudy.model.admin_model.Admin;
import bt.casestudy.model.product_model.Product;
import bt.casestudy.model.order_model.Order;
import bt.casestudy.model.user_model.User;
import bt.casestudy.service.admin_service.IAdminService;
import bt.casestudy.service.admin_service.AdminService;
import bt.casestudy.service.product_service.IProductService;
import bt.casestudy.service.product_service.ProductService;
import bt.casestudy.service.order_service.IOrderService;
import bt.casestudy.service.order_service.OrderService;
import bt.casestudy.service.user_service.IUserService;
import bt.casestudy.service.user_service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

public class AdminServlet extends HttpServlet {
    private IAdminService adminService;
    private IProductService productService;
    private IOrderService orderService;
    private IUserService userService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.adminService = new AdminService();
        this.productService = new ProductService();
        this.orderService = new OrderService();
        this.userService = new UserService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "dashboard";
        }

        // Allow login without session
        if ("login".equals(action)) {
            showAdminLoginForm(request, response);
            return;
        }

        // Check session for other actions
        HttpSession session = request.getSession();
        Admin admin = (Admin) session.getAttribute("admin");

        if (admin == null) {
            response.sendRedirect(request.getContextPath() + "/admin?action=login");
            return;
        }

        switch (action) {
            case "dashboard":
                showDashboard(request, response);
                break;
            case "products":
                listProducts(request, response);
                break;
            case "addProduct":
                showAddProductForm(request, response);
                break;
            case "editProduct":
                showEditProductForm(request, response);
                break;
            case "orders":
                listOrders(request, response);
                break;
            case "users":
                listUsers(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            default:
                showDashboard(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Admin admin = (Admin) session.getAttribute("admin");

        if (admin == null) {
            response.sendRedirect(request.getContextPath() + "/admin?action=login");
            return;
        }

        String action = request.getParameter("action");

        switch (action) {
            case "login":
                handleAdminLogin(request, response);
                break;
            case "saveProduct":
                saveProduct(request, response);
                break;
            case "updateProduct":
                updateProduct(request, response);
                break;
            case "deleteProduct":
                deleteProduct(request, response);
                break;
            case "updateOrderStatus":
                updateOrderStatus(request, response);
                break;
            default:
                doGet(request, response);
        }
    }

    private void showDashboard(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Order> recentOrders = orderService.getOrdersByStatus("PENDING");
        List<Product> products = productService.getAllProducts();
        List<User> users = userService.getAllUsers();

        request.setAttribute("ordersCount", orderService.getAllOrders().size());
        request.setAttribute("productsCount", products.size());
        request.setAttribute("usersCount", users.size());
        request.setAttribute("pendingOrdersCount", recentOrders.size());
        request.setAttribute("recentOrders", recentOrders.stream().limit(5).toList());

        request.setAttribute("pageTitle", "Dashboard");
        request.setAttribute("page", "admin/dashboard-content");
        request.getRequestDispatcher("/layouts/admin.jsp").forward(request, response);
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Product> products = productService.getAllProducts();
        request.setAttribute("products", products);
        request.setAttribute("pageTitle", "Quản Lý Sản Phẩm");
        request.setAttribute("page", "admin/products-content");
        request.getRequestDispatcher("/layouts/admin.jsp").forward(request, response);
    }

    private void showAddProductForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("pageTitle", "Thêm Sản Phẩm");
        request.setAttribute("page", "admin/product-form-content");
        request.getRequestDispatcher("/layouts/admin.jsp").forward(request, response);
    }

    private void showEditProductForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("id"));
        Product product = productService.getProductById(productId);
        request.setAttribute("product", product);
        request.setAttribute("pageTitle", "Chỉnh Sửa Sản Phẩm");
        request.setAttribute("page", "admin/product-form-content");
        request.getRequestDispatcher("/layouts/admin.jsp").forward(request, response);
    }

    private void saveProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String model = request.getParameter("model");
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        int brandId = Integer.parseInt(request.getParameter("brandId"));
        String description = request.getParameter("description");

        Product product = new Product(name, model, categoryId, brandId, description, "ACTIVE");
        productService.saveProduct(product);

        response.sendRedirect(request.getContextPath() + "/admin?action=products");
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String model = request.getParameter("model");
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        int brandId = Integer.parseInt(request.getParameter("brandId"));
        String description = request.getParameter("description");
        String status = request.getParameter("status");

        Product product = new Product(id, name, model, categoryId, brandId, description, status);
        productService.updateProduct(product);

        response.sendRedirect(request.getContextPath() + "/admin?action=products");
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int productId = Integer.parseInt(request.getParameter("id"));
        productService.deleteProduct(productId);
        response.sendRedirect(request.getContextPath() + "/admin?action=products");
    }

    private void listOrders(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Order> orders = orderService.getAllOrders();
        request.setAttribute("orders", orders);
        request.setAttribute("pageTitle", "Quản Lý Đơn Hàng");
        request.setAttribute("page", "admin/orders-content");
        request.getRequestDispatcher("/layouts/admin.jsp").forward(request, response);
    }

    private void updateOrderStatus(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String status = request.getParameter("status");
        orderService.updateOrderStatus(orderId, status);
        response.sendRedirect(request.getContextPath() + "/admin?action=orders");
    }

    private void listUsers(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<User> users = userService.getAllUsers();
        request.setAttribute("users", users);
        request.setAttribute("pageTitle", "Quản Lý Người Dùng");
        request.setAttribute("page", "admin/users-content");
        request.getRequestDispatcher("/layouts/admin.jsp").forward(request, response);
    }

    private void showAdminLoginForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
    }

    private void handleAdminLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Admin admin = adminService.login(email, password);
        if (admin != null) {
            HttpSession session = request.getSession();
            session.setAttribute("admin", admin);
            response.sendRedirect(request.getContextPath() + "/admin?action=dashboard");
        } else {
            request.setAttribute("error", "Email hoặc mật khẩu không chính xác");
            request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
        }
    }

    private void logout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        session.removeAttribute("admin");
        response.sendRedirect(request.getContextPath() + "/");
    }
}
