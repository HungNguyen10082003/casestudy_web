<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="admin-card">
    <div class="admin-card-title">Quản Lý Người Dùng</div>
    
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Họ Tên</th>
                <th>Email</th>
                <th>Số Điện Thoại</th>
                <th>Vai Trò</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="user" items="${users}">
                <tr>
                    <td>${user.id}</td>
                    <td>${user.fullName}</td>
                    <td>${user.email}</td>
                    <td>${user.phone}</td>
                    <td><span class="badge badge-${user.role}">${user.role}</span></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty users}">
        <div class="alert alert-info">Không có người dùng nào.</div>
    </c:if>
</div>
