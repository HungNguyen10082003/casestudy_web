<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="admin-card">
    <div class="admin-card-title">Quản Lý Đơn Hàng</div>
    
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Người Dùng ID</th>
                <th>Tổng Tiền</th>
                <th>Trạng Thái</th>
                <th>Ngày Tạo</th>
                <th>Hành Động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="order" items="${orders}">
                <tr>
                    <td>${order.id}</td>
                    <td>${order.userId}</td>
                    <td><fmt:formatNumber value="${order.total}" pattern="#,##0.00"/> VND</td>
                    <td><span class="badge badge-${order.status}">${order.status}</span></td>
                    <td><fmt:formatDate value="${order.createdAt}" pattern="dd/MM/yyyy HH:mm"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/order?action=detail&id=${order.id}">Xem</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty orders}">
        <div class="alert alert-info">Không có đơn hàng nào.</div>
    </c:if>
</div>
