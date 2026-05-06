<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="admin-card">
    <div class="admin-card-title">
        <c:if test="${empty product}">Thêm Sản Phẩm Mới</c:if>
        <c:if test="${not empty product}">Chỉnh Sửa Sản Phẩm</c:if>
    </div>
    
    <form class="admin-form" method="post" action="${pageContext.request.contextPath}/admin">
        <input type="hidden" name="action" value="${empty product ? 'saveProduct' : 'updateProduct'}">
        <c:if test="${not empty product}">
            <input type="hidden" name="id" value="${product.id}">
        </c:if>
        
        <div class="form-group">
            <label>Tên Sản Phẩm *</label>
            <input type="text" name="name" value="${product.name}" required>
        </div>
        
        <div class="form-group">
            <label>Model *</label>
            <input type="text" name="model" value="${product.model}" required>
        </div>
        
        <div class="form-group">
            <label>Danh Mục ID *</label>
            <input type="number" name="categoryId" value="${product.categoryId}" required>
        </div>
        
        <div class="form-group">
            <label>Thương Hiệu ID *</label>
            <input type="number" name="brandId" value="${product.brandId}" required>
        </div>
        
        <div class="form-group">
            <label>Mô Tả</label>
            <textarea name="description" rows="4">${product.description}</textarea>
        </div>
        
        <c:if test="${not empty product}">
            <div class="form-group">
                <label>Trạng Thái</label>
                <select name="status">
                    <option value="ACTIVE" ${product.status eq 'ACTIVE' ? 'selected' : ''}>ACTIVE</option>
                    <option value="INACTIVE" ${product.status eq 'INACTIVE' ? 'selected' : ''}>INACTIVE</option>
                </select>
            </div>
        </c:if>
        
        <div>
            <button type="submit" class="btn btn-primary">Lưu</button>
            <a href="${pageContext.request.contextPath}/admin?action=products" class="btn btn-secondary">Quay Lại</a>
        </div>
    </form>
</div>
