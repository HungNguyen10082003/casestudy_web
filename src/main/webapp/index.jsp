<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    String contextPath = request.getContextPath();
    Integer userId = (Integer) session.getAttribute("userId");
    
    if (userId != null) {
        // Logged in - show home page
        response.sendRedirect(contextPath + "/product?action=list");
    } else {
        // Not logged in - show login page
        response.sendRedirect(contextPath + "/user?action=login");
    }
%>
