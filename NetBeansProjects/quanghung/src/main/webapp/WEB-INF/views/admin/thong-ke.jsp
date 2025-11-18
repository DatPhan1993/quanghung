<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../layout/header.jsp" %>

<h2>Thống kê</h2>

<div class="stats-section">
    <h3>Tổng quan</h3>
    <div class="stats-grid">
        <div class="stat-card">
            <h4>Tổng đơn hàng</h4>
            <p class="stat-number">${thongKe.tongDonHang}</p>
        </div>
        <div class="stat-card">
            <h4>Doanh thu hôm nay</h4>
            <p class="stat-number"><fmt:formatNumber value="${thongKe.doanhThuHomNay}" type="currency" currencyCode="VND"/></p>
        </div>
        <div class="stat-card">
            <h4>Doanh thu tháng này</h4>
            <p class="stat-number"><fmt:formatNumber value="${thongKe.doanhThuThangNay}" type="currency" currencyCode="VND"/></p>
        </div>
        <div class="stat-card">
            <h4>Doanh thu năm nay</h4>
            <p class="stat-number"><fmt:formatNumber value="${thongKe.doanhThuNamNay}" type="currency" currencyCode="VND"/></p>
        </div>
    </div>
</div>

<div class="stats-section">
    <h3>Sản phẩm bán chạy</h3>
    <table class="admin-table">
        <thead>
            <tr>
                <th>Sản phẩm</th>
                <th>Tổng số lượng bán</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="item" items="${sanPhamBanChay}">
                <tr>
                    <td>${item[0].tenSanPham}</td>
                    <td>${item[1]}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<div class="stats-section">
    <h3>Sản phẩm tồn kho thấp</h3>
    <table class="admin-table">
        <thead>
            <tr>
                <th>Sản phẩm</th>
                <th>Số lượng còn lại</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="sp" items="${sanPhamTonKhoThap}">
                <tr>
                    <td>${sp.tenSanPham}</td>
                    <td>${sp.soLuong}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<a href="${pageContext.request.contextPath}/admin/trang-chu" class="btn">Quay lại</a>

<%@ include file="../layout/footer.jsp" %>

