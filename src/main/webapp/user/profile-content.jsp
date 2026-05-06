<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container py-5">
    <div class="row">
        <div class="col-md-3">
            <div class="card">
                <div class="card-body">
                    <h5 class="card-title">Hồ Sơ Của Tôi</h5>
                    <ul class="list-group">
                        <li class="list-group-item"><a href="#">Thông Tin Cá Nhân</a></li>
                        <li class="list-group-item"><a href="#">Đơn Hàng</a></li>
                        <li class="list-group-item"><a href="#">Địa Chỉ Giao Hàng</a></li>
                        <li class="list-group-item"><a href="#">Yêu Thích</a></li>
                        <li class="list-group-item"><a href="${pageContext.request.contextPath}/user?action=logout">Dang Xuat</a></li>
                    </ul>
                </div>
            </div>
        </div>
        
        <div class="col-md-9">
            <div class="card">
                <div class="card-header">
                    <h5>Thông Tin Cá Nhân</h5>
                </div>
                <div class="card-body">
                    <c:if test="${not empty sessionScope.user}">
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="form-label">Họ Tên</label>
                                <input type="text" class="form-control" value="${sessionScope.user.fullName}" readonly>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Email</label>
                                <input type="email" class="form-control" value="${sessionScope.user.email}" readonly>
                            </div>
                        </div>
                        
                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="form-label">Số Điện Thoại</label>
                                <input type="text" class="form-control" value="${sessionScope.user.phone}" readonly>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Loại Tài Khoản</label>
                                <input type="text" class="form-control" value="${sessionScope.user.role}" readonly>
                            </div>
                        </div>
                        
                        <button class="btn btn-primary">Chỉnh Sửa</button>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</div>
