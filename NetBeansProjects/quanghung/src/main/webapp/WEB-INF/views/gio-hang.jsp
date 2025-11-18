<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="layout/header.jsp" %>

<h2>Giỏ hàng</h2>

<c:if test="${empty chiTietGioHang}">
    <p>Giỏ hàng của bạn đang trống.</p>
    <a href="${pageContext.request.contextPath}/san-pham" class="btn btn-primary">Tiếp tục mua sắm</a>
</c:if>

<c:if test="${not empty chiTietGioHang}">
    <table class="cart-table">
        <thead>
            <tr>
                <th>Sản phẩm</th>
                <th>Đơn giá</th>
                <th>Số lượng</th>
                <th>Thành tiền</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="entry" items="${chiTietGioHang}">
                <tr>
                    <td>
                        <strong>${entry.key.tenSanPham}</strong>
                    </td>
                    <td><fmt:formatNumber value="${entry.key.gia}" type="currency" currencyCode="VND"/></td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/gio-hang/cap-nhat" style="display:inline;">
                            <input type="hidden" name="sanPhamId" value="${entry.key.id}">
                            <input type="number" name="soLuong" value="${entry.value}" min="1" max="${entry.key.soLuong}" style="width:60px;">
                            <button type="submit">Cập nhật</button>
                        </form>
                    </td>
                    <td>
                        <fmt:formatNumber value="${entry.key.gia * entry.value}" type="currency" currencyCode="VND"/>
                    </td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/gio-hang/xoa" style="display:inline;">
                            <input type="hidden" name="sanPhamId" value="${entry.key.id}">
                            <button type="submit" class="btn btn-danger">Xóa</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
        <tfoot>
            <tr>
                <td colspan="3"><strong>Tổng tiền:</strong></td>
                <td><strong><fmt:formatNumber value="${tongTien}" type="currency" currencyCode="VND"/></strong></td>
                <td></td>
            </tr>
        </tfoot>
    </table>
    
    <div class="cart-actions">
        <a href="${pageContext.request.contextPath}/san-pham" class="btn">Tiếp tục mua sắm</a>
        <a href="${pageContext.request.contextPath}/dat-hang" class="btn btn-primary">Đặt hàng</a>
    </div>
</c:if>

<%@ include file="layout/footer.jsp" %>

