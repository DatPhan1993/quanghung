<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/header.jsp" %>

<div class="form-container">
    <h2>Đăng nhập</h2>
    <c:if test="${loi != null}">
        <div class="alert alert-error">${loi}</div>
    </c:if>
    <c:if test="${thanhCong != null}">
        <div class="alert alert-success">${thanhCong}</div>
    </c:if>
    <form method="post" action="${pageContext.request.contextPath}/dang-nhap">
        <div class="form-group">
            <label>Tên đăng nhập:</label>
            <input type="text" name="tenDangNhap" required>
        </div>
        <div class="form-group">
            <label>Mật khẩu:</label>
            <input type="password" name="matKhau" required>
        </div>
        <button type="submit" class="btn btn-primary">Đăng nhập</button>
    </form>
    <p>Chưa có tài khoản? <a href="${pageContext.request.contextPath}/dang-ky">Đăng ký ngay</a></p>
</div>

<%@ include file="layout/footer.jsp" %>

