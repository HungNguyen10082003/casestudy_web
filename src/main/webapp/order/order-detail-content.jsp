<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container py-5">
    <div class="row">
        <div class="col-md-8">
            <div class="card mb-3">
                <div class="card-header">
                    <h5>Chi Tiết Đơn Hàng #${order.id}</h5>
                </div>
                <div class="card-body">
                    <div class="row mb-3">
                        <div class="col-md-6">
                            <p><strong>Trạng Thái:</strong> 
                                <c:if test="${order.status eq 'PENDING'}">
                                    <span class="badge bg-warning">Chờ Xác Nhận</span>
                                </c:if>
                                <c:if test="${order.status eq 'DONE'}">
                                    <span class="badge bg-success">Hoàn Thành</span>
                                </c:if>
                                <c:if test="${order.status eq 'CANCEL'}">
                                    <span class="badge bg-danger">Đã Hủy</span>
                                </c:if>
                            </p>
                            <p><strong>Ngày Tạo:</strong> <fmt:formatDate value="${order.createdAt}" pattern="dd/MM/yyyy HH:mm"/></p>
                        </div>
                        <div class="col-md-6">
                            <p><strong>Địa Chỉ Giao Hàng:</strong> ${order.address}</p>
                            <p><strong>Số Điện Thoại:</strong> ${order.phone}</p>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="card">
                <div class="card-header">
                    <h5>Chi Tiết Sản Phẩm</h5>
                </div>
                <div class="table-responsive">
                    <table class="table table-bordered">
                        <thead>
                            <tr>
                                <th>Tên Sản Phẩm</th>
                                <th>Giá</th>
                                <th>Số Lượng</th>
                                <th>Thành Tiền</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${order.items}">
                                <tr>
                                    <td>${item.productName}</td>
                                    <td><fmt:formatNumber value="${item.price}" pattern="#,##0.00"/> VND</td>
                                    <td>${item.quantity}</td>
                                    <td><fmt:formatNumber value="${item.price * item.quantity}" pattern="#,##0.00"/> VND</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        
        <div class="col-md-4">
            <div class="card">
                <div class="card-header">
                    <h5>Tóm Tắt Đơn Hàng</h5>
                </div>
                <div class="card-body">
                    <div class="d-flex justify-content-between mb-2">
                        <span>Tổng Tiền:</span>
                        <strong><fmt:formatNumber value="${order.total}" pattern="#,##0.00"/> VND</strong>
                    </div>
                    
                    <c:if test="${order.status eq 'PENDING'}">
                        <form method="post" action="${pageContext.request.contextPath}/order?action=cancel">
                            <input type="hidden" name="id" value="${order.id}">
                            <button type="submit" class="btn btn-danger w-100">Hủy Đơn</button>
                        </form>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
    
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/order?action=list" class="btn btn-secondary">Quay Lai</a>
    </div>
</div>
