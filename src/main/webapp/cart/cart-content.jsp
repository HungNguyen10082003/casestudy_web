<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<div class="container py-5">
    <h2>Giỏ Hàng</h2>
    
    <c:if test="${not empty cart.items && cart.items.size() > 0}">
        <div class="row">
            <div class="col-md-8">
                <div class="table-responsive">
                    <table class="table table-bordered">
                        <thead>
                            <tr>
                                <th>Sản Phẩm</th>
                                <th>RAM/Storage</th>
                                <th>Giá</th>
                                <th>Số Lượng</th>
                                <th>Thành Tiền</th>
                                <th>Hành Động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${cart.items}">
                                <tr>
                                    <td>${item.productName}</td>
                                    <td>${item.ram}/${item.storage}</td>
                                    <td><fmt:formatNumber value="${item.price}" pattern="#,##0.00"/> VND</td>
                                    <td>
                                        <form method="post" action="${pageContext.request.contextPath}/cart?action=update" class="d-flex align-items-center">
                                            <input type="hidden" name="variantId" value="${item.variantId}">
                                            <input type="number" name="quantity" value="${item.quantity}" min="1" class="form-control form-control-sm" style="width: 60px;">
                                            <button type="submit" class="btn btn-sm btn-warning ms-2">Cap Nhat</button>
                                        </form>
                                    </td>
                                    <td><fmt:formatNumber value="${item.price * item.quantity}" pattern="#,##0.00"/> VND</td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/cart?action=remove&variantId=${item.variantId}" class="btn btn-sm btn-danger" onclick="return confirm('Xóa sản phẩm này?')">Xóa</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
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
                            <strong><fmt:formatNumber value="${cart.totalPrice}" pattern="#,##0.00"/> VND</strong>
                        </div>
                        <hr>
                        <a href="<c:url value='/cart?action=checkout'/>" class="btn btn-primary w-100 mb-2">Tiến Hành Thanh Toán</a>
                        <a href="<c:url value='/cart?action=clear'/>" class="btn btn-danger w-100">Xóa Giỏ Hàng</a>
                    </div>
                </div>
            </div>
        </div>
    </c:if>
    
    <c:if test="${empty cart.items || cart.items.size() == 0}">
        <div class="alert alert-info">Giỏ hàng của bạn đang trống.</div>
        <a href="${pageContext.request.contextPath}/product?action=list" class="btn btn-primary">Tiep Tuc Mua Sam</a>
    </c:if>
</div>
