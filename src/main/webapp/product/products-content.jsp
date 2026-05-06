<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container py-5">
    <div class="row mb-4">
        <div class="col-md-6">
            <h2>Danh Sách Sản Phẩm</h2>
        </div>
        <div class="col-md-6">
            <form method="get" action="${pageContext.request.contextPath}/product?action=search" class="d-flex">
                <input type="text" name="keyword" class="form-control me-2" placeholder="Tìm kiếm sản phẩm...">
                <button type="submit" class="btn btn-primary">Tìm Kiếm</button>
            </form>
        </div>
    </div>
    
    <div class="row">
        <c:forEach var="product" items="${products}">
            <div class="col-md-4 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">${product.name}</h5>
                        <p class="card-text text-muted">${product.model}</p>
                        <p class="card-text">${product.description}</p>
                        <div class="d-flex justify-content-between align-items-center">
                            <a href="<c:url value='/product?action=detail&id=${product.id}'/>" class="btn btn-sm btn-primary">Xem Chi Tiết</a>
                            <span class="badge bg-success">${product.status}</span>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
    
    <c:if test="${empty products}">
        <div class="alert alert-info">Không có sản phẩm nào.</div>
    </c:if>
</div>
