<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container mt-4">
    <h2>Đơn Hàng Của Tôi</h2>
    
    <table class="table table-striped">
        <thead>
            <tr>
                <th>ID</th>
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
                    <td><fmt:formatNumber value="${order.total}" pattern="#,##0.00"/> VND</td>
                    <td>
                        <c:choose>
                            <c:when test="${order.status == 'PENDING'}">
                                <span class="badge bg-warning">Chờ Xử Lý</span>
                            </c:when>
                            <c:when test="${order.status == 'SHIPPED'}">
                                <span class="badge bg-info">Đang Giao</span>
                            </c:when>
                            <c:when test="${order.status == 'DELIVERED'}">
                                <span class="badge bg-success">Đã Giao</span>
                            </c:when>
                            <c:when test="${order.status == 'CANCELLED'}">
                                <span class="badge bg-danger">Đã Hủy</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge bg-secondary">${order.status}</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td><fmt:formatDate value="${order.createdAt}" pattern="dd/MM/yyyy HH:mm"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/order?action=detail&id=${order.id}" class="btn btn-sm btn-primary">Xem Chi Tiết</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty orders}">
        <div class="alert alert-info">Bạn chưa có đơn hàng nào.</div>
    </c:if>
</div>
