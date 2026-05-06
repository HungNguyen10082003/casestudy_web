<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="admin-card">
    <div class="admin-card-title">Dashboard</div>
    
    <div class="row">
        <div class="col-md-3">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">Tổng Đơn Hàng</h5>
                    <p class="card-text" style="font-size: 24px; color: #0066cc; font-weight: bold;">
                        ${ordersCount}
                    </p>
                </div>
            </div>
        </div>
        
        <div class="col-md-3">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">Tổng Sản Phẩm</h5>
                    <p class="card-text" style="font-size: 24px; color: #00cc00; font-weight: bold;">
                        ${productsCount}
                    </p>
                </div>
            </div>
        </div>
        
        <div class="col-md-3">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">Tổng Người Dùng</h5>
                    <p class="card-text" style="font-size: 24px; color: #ff9900; font-weight: bold;">
                        ${usersCount}
                    </p>
                </div>
            </div>
        </div>
        
        <div class="col-md-3">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">Đơn Hàng Chờ</h5>
                    <p class="card-text" style="font-size: 24px; color: #cc0000; font-weight: bold;">
                        ${pendingOrdersCount}
                    </p>
                </div>
            </div>
        </div>
    </div>
    
    <hr>
    
    <h5>Đơn Hàng Gần Đây</h5>
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Người Dùng</th>
                <th>Tổng Tiền</th>
                <th>Trạng Thái</th>
                <th>Ngày Tạo</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="order" items="${recentOrders}">
                <tr>
                    <td>${order.id}</td>
                    <td>${order.userId}</td>
                    <td><fmt:formatNumber value="${order.total}" pattern="#,##0.00"/> VND</td>
                    <td><span class="badge badge-${order.status}">${order.status}</span></td>
                    <td>
                        <fmt:formatDate value="${order.createdAt}" pattern="dd/MM/yyyy HH:mm"/>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
