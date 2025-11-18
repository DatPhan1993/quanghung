<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="layout/header.jsp" %>

<h2>Chi tiết đơn hàng #${donHang.id}</h2>

<div class="order-detail">
    <div class="order-info">
        <h3>Thông tin đơn hàng</h3>
        <p><strong>Ngày đặt:</strong> <fmt:formatDate value="${donHang.ngayDat}" pattern="dd/MM/yyyy HH:mm"/></p>
        <p><strong>Trạng thái:</strong>
            <c:choose>
                <c:when test="${donHang.trangThai == 'CHO_XAC_NHAN'}">Chờ xác nhận</c:when>
                <c:when test="${donHang.trangThai == 'DANG_XU_LY'}">Đang xử lý</c:when>
                <c:when test="${donHang.trangThai == 'DANG_GIAO'}">Đang giao</c:when>
                <c:when test="${donHang.trangThai == 'HOAN_THANH'}">Hoàn thành</c:when>
                <c:when test="${donHang.trangThai == 'HUY'}">Hủy</c:when>
                <c:otherwise>${donHang.trangThai}</c:otherwise>
            </c:choose>
        </p>
        <p><strong>Địa chỉ giao hàng:</strong> ${donHang.diaChiGiaoHang}</p>
    </div>
    
    <div class="order-items">
        <h3>Chi tiết sản phẩm</h3>
        <table class="order-items-table">
            <thead>
                <tr>
                    <th>Sản phẩm</th>
                    <th>Đơn giá</th>
                    <th>Số lượng</th>
                    <th>Thành tiền</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="chiTiet" items="${donHang.danhSachChiTietDonHang}">
                    <tr>
                        <td>${chiTiet.sanPham.tenSanPham}</td>
                        <td><fmt:formatNumber value="${chiTiet.donGia}" type="currency" currencyCode="VND"/></td>
                        <td>${chiTiet.soLuong}</td>
                        <td><fmt:formatNumber value="${chiTiet.thanhTien}" type="currency" currencyCode="VND"/></td>
                    </tr>
                </c:forEach>
            </tbody>
            <tfoot>
                <tr>
                    <td colspan="3"><strong>Tổng tiền:</strong></td>
                    <td><strong><fmt:formatNumber value="${donHang.tongTien}" type="currency" currencyCode="VND"/></strong></td>
                </tr>
            </tfoot>
        </table>
    </div>
</div>

<a href="${pageContext.request.contextPath}/don-hang" class="btn">Quay lại</a>

<%@ include file="layout/footer.jsp" %>

