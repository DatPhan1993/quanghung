<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="layout/header.jsp" %>

<h2>Lịch sử đơn hàng</h2>

<c:if test="${empty danhSachDonHang}">
    <p>Bạn chưa có đơn hàng nào.</p>
</c:if>

<c:if test="${not empty danhSachDonHang}">
    <table class="order-table">
        <thead>
            <tr>
                <th>Mã đơn</th>
                <th>Ngày đặt</th>
                <th>Tổng tiền</th>
                <th>Trạng thái</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="donHang" items="${danhSachDonHang}">
                <tr>
                    <td>#${donHang.id}</td>
                    <td><fmt:formatDate value="${donHang.ngayDat}" pattern="dd/MM/yyyy HH:mm"/></td>
                    <td><fmt:formatNumber value="${donHang.tongTien}" type="currency" currencyCode="VND"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${donHang.trangThai == 'CHO_XAC_NHAN'}">Chờ xác nhận</c:when>
                            <c:when test="${donHang.trangThai == 'DANG_XU_LY'}">Đang xử lý</c:when>
                            <c:when test="${donHang.trangThai == 'DANG_GIAO'}">Đang giao</c:when>
                            <c:when test="${donHang.trangThai == 'HOAN_THANH'}">Hoàn thành</c:when>
                            <c:when test="${donHang.trangThai == 'HUY'}">Hủy</c:when>
                            <c:otherwise>${donHang.trangThai}</c:otherwise>
                        </c:choose>
                    </td>
                    <td><a href="${pageContext.request.contextPath}/don-hang/${donHang.id}" class="btn btn-primary">Xem chi tiết</a></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</c:if>

<%@ include file="layout/footer.jsp" %>

