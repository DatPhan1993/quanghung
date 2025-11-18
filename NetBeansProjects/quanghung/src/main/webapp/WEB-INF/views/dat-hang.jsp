<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/header.jsp" %>

<h2>Đặt hàng</h2>

<form method="post" action="${pageContext.request.contextPath}/dat-hang">
    <div class="form-group">
        <label>Họ tên:</label>
        <input type="text" value="${nguoiDung.hoTen}" readonly>
    </div>
    <div class="form-group">
        <label>Email:</label>
        <input type="email" value="${nguoiDung.email}" readonly>
    </div>
    <div class="form-group">
        <label>Số điện thoại:</label>
        <input type="text" value="${nguoiDung.soDienThoai}" readonly>
    </div>
    <div class="form-group">
        <label>Địa chỉ giao hàng:</label>
        <textarea name="diaChiGiaoHang" rows="3" required>${nguoiDung.diaChiGiaoHang}</textarea>
    </div>
    <button type="submit" class="btn btn-primary">Xác nhận đặt hàng</button>
    <a href="${pageContext.request.contextPath}/gio-hang" class="btn">Quay lại giỏ hàng</a>
</form>

<%@ include file="layout/footer.jsp" %>

