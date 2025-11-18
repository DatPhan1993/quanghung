<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../layout/header.jsp" %>

<h2>Trang quản trị</h2>

<div class="stats-grid">
    <div class="stat-card">
        <h3>Tổng đơn hàng</h3>
        <p class="stat-number">${thongKe.tongDonHang}</p>
    </div>
    <div class="stat-card">
        <h3>Chờ xác nhận</h3>
        <p class="stat-number">${thongKe.donChoXacNhan}</p>
    </div>
    <div class="stat-card">
        <h3>Đang xử lý</h3>
        <p class="stat-number">${thongKe.donDangXuLy}</p>
    </div>
    <div class="stat-card">
        <h3>Đang giao</h3>
        <p class="stat-number">${thongKe.donDangGiao}</p>
    </div>
    <div class="stat-card">
        <h3>Hoàn thành</h3>
        <p class="stat-number">${thongKe.donHoanThanh}</p>
    </div>
    <div class="stat-card">
        <h3>Doanh thu hôm nay</h3>
        <p class="stat-number"><fmt:formatNumber value="${thongKe.doanhThuHomNay}" type="currency" currencyCode="VND"/></p>
    </div>
    <div class="stat-card">
        <h3>Doanh thu tháng này</h3>
        <p class="stat-number"><fmt:formatNumber value="${thongKe.doanhThuThangNay}" type="currency" currencyCode="VND"/></p>
    </div>
    <div class="stat-card">
        <h3>Doanh thu năm nay</h3>
        <p class="stat-number"><fmt:formatNumber value="${thongKe.doanhThuNamNay}" type="currency" currencyCode="VND"/></p>
    </div>
</div>

<div class="admin-menu">
    <a href="${pageContext.request.contextPath}/admin/san-pham" class="btn btn-primary">Quản lý sản phẩm</a>
    <a href="${pageContext.request.contextPath}/admin/loai-hang" class="btn btn-primary">Quản lý loại hàng</a>
    <a href="${pageContext.request.contextPath}/admin/nha-san-xuat" class="btn btn-primary">Quản lý nhà sản xuất</a>
    <a href="${pageContext.request.contextPath}/admin/don-hang" class="btn btn-primary">Quản lý đơn hàng</a>
    <a href="${pageContext.request.contextPath}/admin/thong-ke" class="btn btn-primary">Thống kê</a>
</div>

<%@ include file="../layout/footer.jsp" %>

