<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/header.jsp" %>

<h2>Quản lý loại hàng</h2>

<div class="admin-section">
    <h3>Thêm loại hàng mới</h3>
    <form method="post" action="${pageContext.request.contextPath}/admin/loai-hang/them" class="admin-form">
        <div class="form-group">
            <label>Tên loại hàng:</label>
            <input type="text" name="tenLoai" required>
        </div>
        <div class="form-group">
            <label>Mô tả:</label>
            <textarea name="moTa" rows="3"></textarea>
        </div>
        <button type="submit" class="btn btn-primary">Thêm loại hàng</button>
    </form>
</div>

<div class="admin-section">
    <h3>Danh sách loại hàng</h3>
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên loại hàng</th>
                <th>Mô tả</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="loai" items="${danhSachLoaiHang}">
                <tr>
                    <td>${loai.id}</td>
                    <td>${loai.tenLoai}</td>
                    <td>${loai.moTa}</td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/admin/loai-hang/cap-nhat" class="inline-form">
                            <input type="hidden" name="id" value="${loai.id}">
                            <input type="text" name="tenLoai" value="${loai.tenLoai}" required>
                            <textarea name="moTa" rows="2">${loai.moTa}</textarea>
                            <button type="submit" class="btn btn-sm">Cập nhật</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/admin/loai-hang/xoa" style="display:inline;">
                            <input type="hidden" name="id" value="${loai.id}">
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

