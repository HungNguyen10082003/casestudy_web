<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="admin-card">
    <div class="admin-card-title">Quản Lý Sản Phẩm</div>
    
    <a href="${pageContext.request.contextPath}/admin?action=addProduct" class="btn btn-primary mb-3">Thêm Sản Phẩm</a>
    
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên</th>
                <th>Model</th>
                <th>Trạng Thái</th>
                <th>Hành Động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${products}">
                <tr>
                    <td>${product.id}</td>
                    <td>${product.name}</td>
                    <td>${product.model}</td>
                    <td><span class="badge badge-${product.status}">${product.status}</span></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin?action=editProduct&id=${product.id}">Sửa</a>
                        <a href="${pageContext.request.contextPath}/admin?action=deleteProduct&id=${product.id}" onclick="return confirm('Bạn chắc chắn?')">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty products}">
        <div class="alert alert-info">Không có sản phẩm nào.</div>
    </c:if>
</div>
