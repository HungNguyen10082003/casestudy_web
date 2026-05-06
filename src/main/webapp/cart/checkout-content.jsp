<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container py-5">
    <h2>Thanh Toán</h2>
    
    <div class="row">
        <div class="col-md-8">
            <div class="card">
                <div class="card-header">
                    <h5>Thông Tin Giao Hàng</h5>
                </div>
                <div class="card-body">
                    <form method="post" action="${pageContext.request.contextPath}/order?action=create">
                        <div class="mb-3">
                            <label for="address" class="form-label">Địa Chỉ Giao Hàng</label>
                            <textarea class="form-control" id="address" name="address" rows="3" required></textarea>
                        </div>
                        
                        <div class="mb-3">
                            <label for="phone" class="form-label">Số Điện Thoại</label>
                            <input type="tel" class="form-control" id="phone" name="phone" required>
                        </div>
                        
                        <button type="submit" class="btn btn-success">Đặt Hàng</button>
                        <a href="${pageContext.request.contextPath}/cart?action=list" class="btn btn-secondary">Quay Lai</a>
                    </form>
                </div>
            </div>
        </div>
        
        <div class="col-md-4">
            <div class="card">
                <div class="card-header">
                    <h5>Tóm Tắt Đơn Hàng</h5>
                </div>
                <div class="card-body">
                    <c:forEach var="item" items="${cart.items}">
                        <div class="d-flex justify-content-between mb-2">
                            <span>${item.productName} (x${item.quantity})</span>
                            <strong><fmt:formatNumber value="${item.price * item.quantity}" pattern="#,##0.00"/> VND</strong>
                        </div>
                    </c:forEach>
                    <hr>
                    <div class="d-flex justify-content-between">
                        <span>Tổng Tiền:</span>
                        <strong><fmt:formatNumber value="${cart.totalPrice}" pattern="#,##0.00"/> VND</strong>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
