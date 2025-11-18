<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle != null ? pageTitle : 'Cửa hàng Văn phòng phẩm'}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
    <header>
        <div class="container">
            <div class="logo">
                <h1><a href="${pageContext.request.contextPath}/trang-chu">Văn phòng phẩm</a></h1>
            </div>
            <nav>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/trang-chu">Trang chủ</a></li>
                    <li><a href="${pageContext.request.contextPath}/san-pham">Sản phẩm</a></li>
                    <c:if test="${sessionScope.nguoiDung != null}">
                        <li><a href="${pageContext.request.contextPath}/gio-hang">Giỏ hàng</a></li>
                        <li><a href="${pageContext.request.contextPath}/don-hang">Đơn hàng</a></li>
                        <li><a href="${pageContext.request.contextPath}/thong-tin-ca-nhan">Thông tin cá nhân</a></li>
                        <c:if test="${sessionScope.nguoiDung.vaiTro == 'ADMIN'}">
                            <li><a href="${pageContext.request.contextPath}/admin/trang-chu">Quản trị</a></li>
                        </c:if>
                        <li><a href="${pageContext.request.contextPath}/dang-xuat">Đăng xuất</a></li>
                    </c:if>
                    <c:if test="${sessionScope.nguoiDung == null}">
                        <li><a href="${pageContext.request.contextPath}/dang-nhap">Đăng nhập</a></li>
                        <li><a href="${pageContext.request.contextPath}/dang-ky">Đăng ký</a></li>
                    </c:if>
                </ul>
            </nav>
        </div>
    </header>
    <main class="container">

