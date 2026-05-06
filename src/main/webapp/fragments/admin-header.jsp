<%--
  Created by IntelliJ IDEA.
  User: HAI DANG
  Date: 4/20/2026
  Time: 11:03 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="admin-header">
    <div class="admin-logo">
        <a href="${pageContext.request.contextPath}/admin?action=dashboard" style="color: white; text-decoration: none;">
            DT PhoneStore Admin
        </a>
    </div>
    
    <nav class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin?action=dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin?action=products">San Pham</a>
        <a href="${pageContext.request.contextPath}/admin?action=orders">Don Hang</a>
        <a href="${pageContext.request.contextPath}/admin?action=users">Nguoi Dung</a>
        <a href="${pageContext.request.contextPath}/user?action=logout">Dang Xuat</a>
    </nav>
</header>
