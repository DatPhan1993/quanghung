<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/header.jsp" %>

<div class="form-container">
    <h2>Đăng ký tài khoản</h2>
    <c:if test="${loi != null}">
        <div class="alert alert-error">${loi}</div>
    </c:if>
    <form method="post" action="${pageContext.request.contextPath}/dang-ky">
        <div class="form-group">
            <label>Họ tên:</label>
            <input type="text" name="hoTen" required>
        </div>
        <div class="form-group">
            <label>Email:</label>
            <input type="email" name="email" required>
        </div>
        <div class="form-group">
            <label>Số điện thoại:</label>
            <input type="text" name="soDienThoai">
        </div>
        <div class="form-group">
            <label>Tên đăng nhập:</label>
            <input type="text" name="tenDangNhap" required>
        </div>
        <div class="form-group">
            <label>Mật khẩu:</label>
            <input type="password" name="matKhau" required>
        </div>
        <div class="form-group">
            <label>Địa chỉ giao hàng:</label>
            <textarea name="diaChiGiaoHang" rows="3"></textarea>
        </div>
        <button type="submit" class="btn btn-primary">Đăng ký</button>
    </form>
    <p>Đã có tài khoản? <a href="${pageContext.request.contextPath}/dang-nhap">Đăng nhập ngay</a></p>
</div>

<%@ include file="layout/footer.jsp" %>

