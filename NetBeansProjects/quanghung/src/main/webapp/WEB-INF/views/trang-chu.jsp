<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="layout/header.jsp" %>

<div class="hero">
    <h2>Chào mừng đến với cửa hàng Văn phòng phẩm</h2>
    <p>Nơi cung cấp đầy đủ các sản phẩm văn phòng chất lượng cao</p>
</div>

<div class="danh-muc">
    <h3>Danh mục sản phẩm</h3>
    <div class="danh-muc-grid">
        <c:forEach var="loaiHang" items="${danhSachLoaiHang}">
            <div class="danh-muc-item">
                <a href="${pageContext.request.contextPath}/san-pham?loaiHangId=${loaiHang.id}">
                    <h4>${loaiHang.tenLoai}</h4>
                </a>
            </div>
        </c:forEach>
    </div>
</div>

<%@ include file="layout/footer.jsp" %>

