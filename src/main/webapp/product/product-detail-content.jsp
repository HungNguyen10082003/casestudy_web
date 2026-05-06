<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container py-5">
    <c:if test="${not empty product}">
        <div class="row">
            <div class="col-md-6">
                <div class="card">
                    <img src="https://via.placeholder.com/400" class="card-img-top" alt="${product.name}">
                </div>
            </div>
            
            <div class="col-md-6">
                <h2>${product.name}</h2>
                <p class="text-muted">${product.model}</p>
                <p class="lead">${product.description}</p>
                
                <div class="mb-3">
                    <span class="badge bg-success">${product.status}</span>
                </div>
                
                <form method="post" action="${pageContext.request.contextPath}/cart?action=add">
                    <input type="hidden" name="productId" value="${product.id}">
                    <input type="hidden" name="productName" value="${product.name}">
                    <input type="hidden" name="price" value="5000000">
                    
                    <div class="mb-3">
                        <label for="variant" class="form-label">Chọn Phiên Bản</label>
                        <select class="form-select" id="variant" name="variantId" required>
                            <option value="">-- Chọn Phiên Bản --</option>
                            <option value="1" data-price="5000000" data-ram="4GB" data-storage="64GB">4GB/64GB - 5.000.000 VND</option>
                            <option value="2" data-price="6500000" data-ram="6GB" data-storage="128GB">6GB/128GB - 6.500.000 VND</option>
                            <option value="3" data-price="8000000" data-ram="8GB" data-storage="256GB">8GB/256GB - 8.000.000 VND</option>
                        </select>
                    </div>
                    
                    <input type="hidden" name="ram" value="4GB">
                    <input type="hidden" name="storage" value="64GB">
                    
                    <div class="mb-3">
                        <label for="quantity" class="form-label">Số Lượng</label>
                        <input type="number" class="form-control" id="quantity" name="quantity" value="1" min="1" required>
                    </div>
                    
                    <button type="submit" class="btn btn-primary btn-lg w-100">Thêm Vào Giỏ Hàng</button>
                </form>
            </div>
        </div>
    </c:if>
    
    <c:if test="${empty product}">
        <div class="alert alert-warning">Sản phẩm không tồn tại.</div>
    </c:if>
    
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/product?action=list" class="btn btn-secondary">Quay Lai</a>
    </div>
</div>
