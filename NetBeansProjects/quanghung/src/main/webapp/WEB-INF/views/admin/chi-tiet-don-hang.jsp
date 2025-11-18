<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../layout/header.jsp" %>

<h2>Chi tiết đơn hàng #${donHang.id}</h2>

<div class="order-detail">
    <div class="order-info">
        <h3>Thông tin đơn hàng</h3>
        <p><strong>Khách hàng:</strong> ${donHang.nguoiDung.hoTen}</p>
        <p><strong>Email:</strong> ${donHang.nguoiDung.email}</p>
        <p><strong>SĐT:</strong> ${donHang.nguoiDung.soDienThoai}</p>
        <p><strong>Ngày đặt:</strong> <fmt:formatDate value="${donHang.ngayDat}" pattern="dd/MM/yyyy HH:mm"/></p>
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
    
    <div class="order-status">
        <h3>Cập nhật trạng thái</h3>
        <form method="post" action="${pageContext.request.contextPath}/admin/don-hang/cap-nhat-trang-thai">
            <input type="hidden" name="id" value="${donHang.id}">
            <select name="trangThai">
                <option value="CHO_XAC_NHAN" ${donHang.trangThai == 'CHO_XAC_NHAN' ? 'selected' : ''}>Chờ xác nhận</option>
                <option value="DANG_XU_LY" ${donHang.trangThai == 'DANG_XU_LY' ? 'selected' : ''}>Đang xử lý</option>
                <option value="DANG_GIAO" ${donHang.trangThai == 'DANG_GIAO' ? 'selected' : ''}>Đang giao</option>
                <option value="HOAN_THANH" ${donHang.trangThai == 'HOAN_THANH' ? 'selected' : ''}>Hoàn thành</option>
                <option value="HUY" ${donHang.trangThai == 'HUY' ? 'selected' : ''}>Hủy</option>
            </select>
            <button type="submit" class="btn btn-primary">Cập nhật</button>
        </form>
    </div>
</div>

<a href="${pageContext.request.contextPath}/admin/don-hang" class="btn">Quay lại</a>

<%@ include file="../layout/footer.jsp" %>

