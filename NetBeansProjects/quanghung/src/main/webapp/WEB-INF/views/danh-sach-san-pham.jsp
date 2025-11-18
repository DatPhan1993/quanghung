<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="layout/header.jsp" %>

<h2>Sản phẩm</h2>

<div class="filter-section">
    <form method="get" action="${pageContext.request.contextPath}/san-pham" class="search-form">
        <input type="text" name="tuKhoa" placeholder="Tìm kiếm sản phẩm..." value="${tuKhoa}">
        <button type="submit">Tìm kiếm</button>
    </form>
    
    <div class="category-filter">
        <a href="${pageContext.request.contextPath}/san-pham" class="btn ${loaiHangId == null ? 'active' : ''}">Tất cả</a>
        <c:forEach var="loai" items="${danhSachLoaiHang}">
            <a href="${pageContext.request.contextPath}/san-pham?loaiHangId=${loai.id}" class="btn ${loaiHangId == loai.id ? 'active' : ''}">${loai.tenLoai}</a>
        </c:forEach>
    </div>
</div>

<div class="product-grid">
    <c:forEach var="sanPham" items="${danhSachSanPham}">
        <div class="product-card">
            <div class="product-image-wrapper">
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
            <h3>${sanPham.tenSanPham}</h3>
            <p class="price"><fmt:formatNumber value="${sanPham.gia}" type="currency" currencyCode="VND"/></p>
            <p class="stock">Số lượng còn: <strong>${sanPham.soLuong}</strong></p>
            <a href="${pageContext.request.contextPath}/san-pham/${sanPham.id}" class="btn btn-primary">Xem chi tiết</a>
        </div>
    </c:forEach>
</div>

<c:if test="${not empty loi}">
    <div class="alert alert-error">
        <strong>Lỗi:</strong> ${loi}
        <p>Vui lòng kiểm tra:</p>
        <ul>
            <li>Database đã được tạo chưa? (Chạy script: src/main/resources/init-database.sql)</li>
            <li>MySQL đang chạy không?</li>
            <li>Xem logs của Tomcat để biết lỗi chi tiết</li>
        </ul>
    </div>
</c:if>

<c:if test="${empty danhSachSanPham && empty loi}">
    <p>Không tìm thấy sản phẩm nào. Vui lòng thêm sản phẩm vào database.</p>
</c:if>

<%@ include file="layout/footer.jsp" %>

