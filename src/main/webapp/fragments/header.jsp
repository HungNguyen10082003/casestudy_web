<%--
  Created by IntelliJ IDEA.
  User: HAI DANG
  Date: 4/20/2026
  Time: 11:02 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="site-header">
    <div class="container nav-wrap">
        <a href="${pageContext.request.contextPath}/user?action=home" class="logo">
            <span class="logo-mark">DT</span>
            <span class="logo-text">PhoneStore</span>
        </a>

        <nav class="top-nav">
            <a href="${pageContext.request.contextPath}/product?action=list">San Pham</a>
            <a href="#footer">Lien He</a>

            <c:if test="${empty sessionScope.userId}">
                <a href="${pageContext.request.contextPath}/user?action=login" class="nav-link">Dang Nhap</a>
                <a href="${pageContext.request.contextPath}/user?action=register" class="nav-link">Dang Ky</a>
            </c:if>
            
            <c:if test="${not empty sessionScope.userId}">
                <a href="${pageContext.request.contextPath}/cart?action=list" class="nav-link">Gio Hang</a>
                <a href="${pageContext.request.contextPath}/order?action=list" class="nav-link">Don Hang</a>
                <a href="${pageContext.request.contextPath}/user?action=profile" class="nav-link">Ho So</a>
                
                <c:if test="${sessionScope.userRole eq 'ADMIN'}">
                    <a href="${pageContext.request.contextPath}/admin?action=dashboard" class="nav-link btn-admin">Admin</a>
                </c:if>
                
                <span class="nav-user-chip">Xin chao</span>
                <a href="${pageContext.request.contextPath}/user?action=logout" class="nav-link btn-logout">Dang Xuat</a>
            </c:if>
        </nav>
    </div>
</header>