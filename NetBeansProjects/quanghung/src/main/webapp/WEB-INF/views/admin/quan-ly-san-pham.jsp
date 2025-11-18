<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../layout/header.jsp" %>

<h2>Quản lý sản phẩm</h2>

<c:if test="${param.thanhCong != null}">
    <div class="alert alert-success">
        <c:choose>
            <c:when test="${param.thanhCong == 'ThemThanhCong'}">
                Thêm sản phẩm thành công!
            </c:when>
            <c:when test="${param.thanhCong == 'CapNhatThanhCong'}">
                Cập nhật sản phẩm thành công!
            </c:when>
            <c:when test="${param.thanhCong == 'XoaThanhCong'}">
                Xóa sản phẩm thành công!
            </c:when>
        </c:choose>
    </div>
</c:if>

<c:if test="${param.loi != null}">
    <div class="alert alert-error">
        <c:choose>
            <c:when test="${param.loi == 'MaSanPhamDaTonTai'}">
                Mã sản phẩm đã tồn tại! Vui lòng chọn mã khác.
            </c:when>
            <c:when test="${param.loi == 'SanPhamKhongTonTai'}">
                Sản phẩm không tồn tại!
            </c:when>
            <c:when test="${param.loi == 'LoiKhiThem'}">
                Có lỗi xảy ra khi thêm sản phẩm. Vui lòng thử lại.
            </c:when>
            <c:when test="${param.loi == 'LoiKhiXoa'}">
                Có lỗi xảy ra khi xóa sản phẩm. Vui lòng thử lại.
            </c:when>
            <c:otherwise>
                Có lỗi xảy ra: ${param.loi}
            </c:otherwise>
        </c:choose>
    </div>
</c:if>

<div class="admin-section">
    <h3>Thêm sản phẩm mới</h3>
    <form method="post" action="${pageContext.request.contextPath}/admin/san-pham/them" enctype="multipart/form-data" class="admin-form">
        <div class="form-group">
            <label>Tên sản phẩm:</label>
            <input type="text" name="tenSanPham" required>
        </div>
        <div class="form-group">
            <label>Mã sản phẩm:</label>
            <input type="text" name="maSanPham" required>
        </div>
        <div class="form-group">
            <label>Giá:</label>
            <input type="number" name="gia" step="0.01" required>
        </div>
        <div class="form-group">
            <label>Số lượng:</label>
            <input type="number" name="soLuong" required>
        </div>
        <div class="form-group">
            <label>Loại hàng:</label>
            <select name="loaiHangId" required>
                <c:forEach var="loai" items="${danhSachLoaiHang}">
                    <option value="${loai.id}">${loai.tenLoai}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label>Nhà sản xuất:</label>
            <select name="nhaSanXuatId">
                <option value="">-- Chọn nhà sản xuất --</option>
                <c:forEach var="nsx" items="${danhSachNhaSanXuat}">
                    <option value="${nsx.id}">${nsx.tenNhaSanXuat}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label>Hình ảnh:</label>
            <input type="file" name="hinhAnh" accept="image/*">
        </div>
        <div class="form-group">
            <label>Mô tả:</label>
            <textarea name="moTa" rows="4"></textarea>
        </div>
        <button type="submit" class="btn btn-primary">Thêm sản phẩm</button>
    </form>
</div>

<div class="admin-section">
    <h3>Danh sách sản phẩm</h3>
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên sản phẩm</th>
                <th>Mã SP</th>
                <th>Giá</th>
                <th>Số lượng</th>
                <th>Loại hàng</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="sp" items="${danhSachSanPham}">
                <tr>
                    <td>${sp.id}</td>
                    <td>${sp.tenSanPham}</td>
                    <td>${sp.maSanPham}</td>
                    <td><fmt:formatNumber value="${sp.gia}" type="currency" currencyCode="VND"/></td>
                    <td>${sp.soLuong}</td>
                    <td>${sp.loaiHang.tenLoai}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/admin/san-pham/sua/${sp.id}" class="btn btn-sm">Sửa</a>
                        <form method="post" action="${pageContext.request.contextPath}/admin/san-pham/xoa" style="display:inline;" onsubmit="return confirm('Bạn có chắc chắn muốn xóa sản phẩm này?');">
                            <input type="hidden" name="id" value="${sp.id}">
                            <button type="submit" class="btn btn-sm btn-danger">Xóa</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<a href="${pageContext.request.contextPath}/admin/trang-chu" class="btn">Quay lại</a>

<%@ include file="../layout/footer.jsp" %>

