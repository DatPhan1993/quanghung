<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/header.jsp" %>

<h2>Thông tin cá nhân</h2>

<c:if test="${thanhCong != null}">
    <div class="alert alert-success">${thanhCong}</div>
</c:if>

<form method="post" action="${pageContext.request.contextPath}/thong-tin-ca-nhan">
    <div class="form-group">
        <label>Họ tên:</label>
        <input type="text" name="hoTen" value="${nguoiDung.hoTen}" required>
    </div>
    <div class="form-group">
        <label>Email:</label>
        <input type="email" name="email" value="${nguoiDung.email}" required>
    </div>
    <div class="form-group">
        <label>Số điện thoại:</label>
        <input type="text" name="soDienThoai" value="${nguoiDung.soDienThoai}">
    </div>
    <div class="form-group">
        <label>Địa chỉ giao hàng:</label>
        <textarea name="diaChiGiaoHang" rows="3">${nguoiDung.diaChiGiaoHang}</textarea>
    </div>
    <button type="submit" class="btn btn-primary">Cập nhật</button>
</form>

<%@ include file="layout/footer.jsp" %>

