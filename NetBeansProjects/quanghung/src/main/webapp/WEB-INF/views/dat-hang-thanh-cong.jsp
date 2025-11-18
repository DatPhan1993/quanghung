<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/header.jsp" %>

<div class="success-message">
    <h2>Đặt hàng thành công!</h2>
    <p>Cảm ơn bạn đã đặt hàng. Chúng tôi sẽ xử lý đơn hàng của bạn sớm nhất có thể.</p>
    <a href="${pageContext.request.contextPath}/don-hang" class="btn btn-primary">Xem đơn hàng</a>
    <a href="${pageContext.request.contextPath}/trang-chu" class="btn">Về trang chủ</a>
</div>

<%@ include file="layout/footer.jsp" %>

