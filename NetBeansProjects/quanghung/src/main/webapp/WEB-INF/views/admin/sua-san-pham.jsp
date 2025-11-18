<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../layout/header.jsp" %>

<h2>Sửa sản phẩm</h2>

<c:if test="${param.loi != null}">
    <div class="alert alert-error">
        <c:choose>
            <c:when test="${param.loi == 'MaSanPhamDaTonTai'}">
                Mã sản phẩm đã tồn tại! Vui lòng chọn mã khác.
            </c:when>
            <c:when test="${param.loi == 'LoiKhiCapNhat'}">
                Có lỗi xảy ra khi cập nhật sản phẩm. Vui lòng thử lại.
            </c:when>
            <c:otherwise>
                Có lỗi xảy ra: ${param.loi}
            </c:otherwise>
        </c:choose>
    </div>
</c:if>

<div class="admin-section">
    <form method="post" action="${pageContext.request.contextPath}/admin/san-pham/cap-nhat" enctype="multipart/form-data" class="admin-form">
        <input type="hidden" name="id" value="${sanPham.id}">
        
        <div class="form-group">
            <label>Tên sản phẩm:</label>
            <input type="text" name="tenSanPham" value="${sanPham.tenSanPham}" required>
        </div>
        
        <div class="form-group">
            <label>Mã sản phẩm:</label>
            <input type="text" name="maSanPham" value="${sanPham.maSanPham}" required>
        </div>
        
        <div class="form-group">
            <label>Giá:</label>
            <input type="number" name="gia" step="0.01" value="${sanPham.gia}" required>
        </div>
        
        <div class="form-group">
            <label>Số lượng:</label>
            <input type="number" name="soLuong" value="${sanPham.soLuong}" required>
        </div>
        
        <div class="form-group">
            <label>Loại hàng:</label>
            <select name="loaiHangId" required>
                <c:forEach var="loai" items="${danhSachLoaiHang}">
                    <option value="${loai.id}" ${sanPham.loaiHang.id == loai.id ? 'selected' : ''}>${loai.tenLoai}</option>
                </c:forEach>
            </select>
        </div>
        
        <div class="form-group">
            <label>Nhà sản xuất:</label>
            <select name="nhaSanXuatId">
                <option value="">-- Chọn nhà sản xuất --</option>
                <c:forEach var="nsx" items="${danhSachNhaSanXuat}">
                    <option value="${nsx.id}" ${sanPham.nhaSanXuat != null && sanPham.nhaSanXuat.id == nsx.id ? 'selected' : ''}>${nsx.tenNhaSanXuat}</option>
                </c:forEach>
            </select>
        </div>
        
        <div class="form-group">
            <label>Hình ảnh hiện tại:</label>
            <c:if test="${sanPham.hinhAnh != null && not empty sanPham.hinhAnh}">
                <div style="margin-bottom: 10px;">
                    <c:choose>
                        <c:when test="${sanPham.hinhAnh.startsWith('/resources/')}">
                            <img src="${pageContext.request.contextPath}${sanPham.hinhAnh}" alt="${sanPham.tenSanPham}" style="max-width: 200px; max-height: 200px;">
                        </c:when>
                        <c:otherwise>
                            <img src="${sanPham.hinhAnh}" alt="${sanPham.tenSanPham}" style="max-width: 200px; max-height: 200px;">
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:if>
            <label>Thay đổi hình ảnh (để trống nếu không muốn thay đổi):</label>
            <input type="file" name="hinhAnh" accept="image/*">
        </div>
        
        <div class="form-group">
            <label>Mô tả:</label>
            <textarea name="moTa" rows="4">${sanPham.moTa}</textarea>
        </div>
        
        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Cập nhật sản phẩm</button>
            <a href="${pageContext.request.contextPath}/admin/san-pham" class="btn">Hủy</a>
        </div>
    </form>
</div>

<%@ include file="../layout/footer.jsp" %>

