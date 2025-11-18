<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="layout/header.jsp" %>

<div class="product-detail">
    <div class="product-image">
        <c:choose>
            <c:when test="${sanPham.hinhAnh != null && not empty sanPham.hinhAnh}">
                <c:choose>
                    <c:when test="${sanPham.hinhAnh.startsWith('/resources/')}">
                        <img src="${pageContext.request.contextPath}${sanPham.hinhAnh}" alt="${sanPham.tenSanPham}" onerror="this.src='${pageContext.request.contextPath}/resources/images/placeholder.jpg'">
                    </c:when>
                    <c:otherwise>
                        <img src="${sanPham.hinhAnh}" alt="${sanPham.tenSanPham}" onerror="this.src='${pageContext.request.contextPath}/resources/images/placeholder.jpg'">
                    </c:otherwise>
                </c:choose>
            </c:when>
            <c:otherwise>
                <img src="${pageContext.request.contextPath}/resources/images/placeholder.jpg" alt="${sanPham.tenSanPham}">
            </c:otherwise>
        </c:choose>
    </div>
    <div class="product-info">
        <h2>${sanPham.tenSanPham}</h2>
        <p class="price"><fmt:formatNumber value="${sanPham.gia}" type="currency" currencyCode="VND"/></p>
        <p><strong>Mã sản phẩm:</strong> ${sanPham.maSanPham}</p>
        <p><strong>Loại hàng:</strong> ${sanPham.loaiHang.tenLoai}</p>
        <c:if test="${sanPham.nhaSanXuat != null}">
            <p><strong>Nhà sản xuất:</strong> ${sanPham.nhaSanXuat.tenNhaSanXuat}</p>
        </c:if>
        <p><strong>Số lượng còn:</strong> ${sanPham.soLuong}</p>
        <c:if test="${sanPham.moTa != null}">
            <div class="description">
                <h3>Mô tả:</h3>
                <p>${sanPham.moTa}</p>
            </div>
        </c:if>
        
        <c:if test="${sessionScope.nguoiDung != null && sanPham.soLuong > 0}">
            <form method="post" action="${pageContext.request.contextPath}/gio-hang/them" class="add-to-cart">
                <input type="hidden" name="sanPhamId" value="${sanPham.id}">
                <label>Số lượng:</label>
                <input type="number" name="soLuong" value="1" min="1" max="${sanPham.soLuong}" required>
                <button type="submit" class="btn btn-primary">Thêm vào giỏ hàng</button>
            </form>
        </c:if>
        
        <c:if test="${sanPham.soLuong == 0}">
            <p class="out-of-stock">Hết hàng</p>
        </c:if>
    </div>
</div>

<%@ include file="layout/footer.jsp" %>

