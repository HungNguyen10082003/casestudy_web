package bt.casestudy.controller;

import bt.casestudy.model.user_model.User;
import bt.casestudy.service.user_service.IUserService;
import bt.casestudy.service.user_service.UserService;
import bt.casestudy.service.cart_service.ICartService;
import bt.casestudy.service.cart_service.CartService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class UserServlet extends HttpServlet {
    private IUserService userService;
    private ICartService cartService;

    @Override
    public void init() throws ServletException {
        super.init();
        this.userService = new UserService();
        this.cartService = new CartService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "home";
        }

        switch (action) {
            case "home":
                showLoginForm(request, response);
                break;
            case "login":
                showLoginForm(request, response);
                break;
            case "register":
                showRegisterForm(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            case "profile":
                showProfile(request, response);
                break;
            default:
                showLoginForm(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect(request.getContextPath() + "/user?action=login");
            return;
        }

        switch (action) {
            case "login":
                handleLogin(request, response);
                break;
            case "register":
                handleRegister(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/user?action=login");
        }
    }

    private void showLoginForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("pageTitle", "Đăng Nhập");
        request.setAttribute("page", "auth/login-content");
        request.getRequestDispatcher("/layouts/auth.jsp").forward(request, response);
    }

    private void showRegisterForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("pageTitle", "Đăng Ký");
        request.setAttribute("page", "auth/register-content");
        request.getRequestDispatcher("/layouts/auth.jsp").forward(request, response);
    }

    private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = userService.login(email, password);
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getFullName());
            
            // Create cart for user
            cartService.createCart(user.getId());
            
            response.sendRedirect(request.getContextPath() + "/");
        } else {
            request.setAttribute("error", "Email hoặc mật khẩu không chính xác");
            showLoginForm(request, response);
        }
    }

    private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String phone = request.getParameter("phone");

        // Validate
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu không trùng khớp");
            showRegisterForm(request, response);
            return;
        }

        User newUser = new User(fullName, email, password, phone, "USER");
        User registeredUser = userService.register(newUser);

        if (registeredUser != null) {
            request.setAttribute("success", "Đăng ký thành công, vui lòng đăng nhập");
            showLoginForm(request, response);
        } else {
            request.setAttribute("error", "Email đã tồn tại hoặc thông tin không hợp lệ");
            showRegisterForm(request, response);
        }
    }

    private void logout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        session.removeAttribute("user");
        session.removeAttribute("userId");
        session.removeAttribute("userName");
        response.sendRedirect(request.getContextPath() + "/");
    }

    private void showProfile(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/user?action=login");
            return;
        }

        request.setAttribute("pageTitle", "Hồ Sơ Người Dùng");
        request.setAttribute("page", "user/profile-content");
        request.getRequestDispatcher("/layouts/main.jsp").forward(request, response);
    }
}
