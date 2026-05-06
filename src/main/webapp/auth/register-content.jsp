<%--
  Created by IntelliJ IDEA.
  User: HAI DANG
  Date: 4/20/2026
  Time: 11:04 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="login-bg"></div>

<header class="auth-header">
    <a href="${pageContext.request.contextPath}/user?action=home" class="brand-link">
        <span class="brand-badge">DT</span>
        <span class="brand-name">PhoneStore</span>
    </a>

    <nav class="auth-nav">
        <a href="${pageContext.request.contextPath}/user?action=home">Trang Chu</a>
        <a href="${pageContext.request.contextPath}/product?action=list">San Pham</a>
        <a href="${pageContext.request.contextPath}/user?action=login">Dang Nhap</a>
    </nav>
</header>

<main class="auth-main auth-main-register">

    <!-- LEFT -->
    <section class="auth-panel info-panel">
        <p class="mini-title">Tài khoản mới</p>

        <h1>
            Tạo tài khoản để đặt hàng và theo dõi đơn hàng nhanh hơn
        </h1>

        <ul class="benefit-list">
            <li>Giỏ hàng lưu tạm trong phiên đăng nhập.</li>
            <li>Dang ky 1 lan, mua sam va xem don hang nhieu lan.</li>
            <li>Giao dien dong bo voi trang san pham va admin.</li>
        </ul>

        <div class="chip-row">
            <span>Nhanh</span>
            <span>An toan</span>
            <span>Ho tro mua hang</span>
        </div>
    </section>

    <!-- RIGHT -->
    <section class="auth-panel form-panel">

        <p class="mini-title">Bat dau ngay</p>
        <h2>Dang ky tai khoan</h2>

        <!-- ERROR -->
        <c:if test="${not empty error}">
            <p class="error-box">${error}</p>
        </c:if>

        <form class="login-form"
              action="${pageContext.request.contextPath}/user?action=register"
              method="post">

            <!-- NAME -->
            <div class="field">
                <label>Ho ten</label>
                <input type="text"
                       name="fullName"
                       placeholder="Nhap ho ten"
                       required />
            </div>

            <!-- EMAIL -->
            <div class="field">
                <label>Email</label>
                <input type="email"
                       name="email"
                       placeholder="Nhap email"
                       required />
            </div>

            <!-- PHONE -->
            <div class="field">
                <label>So dien thoai</label>
                <input type="text"
                       name="phone"
                       placeholder="Nhap so dien thoai" />
            </div>

            <!-- PASSWORD -->
            <div class="field">
                <label>Mat khau</label>
                <input type="password"
                       name="password"
                       placeholder="Nhap mat khau"
                       required />
            </div>

            <!-- CONFIRM -->
            <div class="field">
                <label>Xac nhan mat khau</label>
                <input type="password"
                       name="confirmPassword"
                       placeholder="Nhap lai mat khau"
                       required />
            </div>

            <button class="submit-btn" type="submit">
                Tao tai khoan
            </button>

        </form>

        <p class="signup-text">
            Da co tai khoan?
            <a href="${pageContext.request.contextPath}/user?action=login">
                Dang nhap ngay
            </a>
        </p>

    </section>

</main>
