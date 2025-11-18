<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../layout/header.jsp" %>

<h2>Quản lý nhà sản xuất</h2>

<div class="admin-section">
    <h3>Thêm nhà sản xuất mới</h3>
    <form method="post" action="${pageContext.request.contextPath}/admin/nha-san-xuat/them" class="admin-form">
        <div class="form-group">
            <label>Tên nhà sản xuất:</label>
            <input type="text" name="tenNhaSanXuat" required>
        </div>
        <div class="form-group">
            <label>Địa chỉ:</label>
            <input type="text" name="diaChi">
        </div>
        <div class="form-group">
            <label>Số điện thoại:</label>
            <input type="text" name="soDienThoai">
        </div>
        <button type="submit" class="btn btn-primary">Thêm nhà sản xuất</button>
    </form>
</div>

<div class="admin-section">
    <h3>Danh sách nhà sản xuất</h3>
    <table class="admin-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên nhà sản xuất</th>
                <th>Địa chỉ</th>
                <th>Số điện thoại</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="nsx" items="${danhSachNhaSanXuat}">
                <tr>
                    <td>${nsx.id}</td>
                    <td>${nsx.tenNhaSanXuat}</td>
                    <td>${nsx.diaChi}</td>
                    <td>${nsx.soDienThoai}</td>
                    <td>
                        <form method="post" action="${pageContext.request.contextPath}/admin/nha-san-xuat/cap-nhat" class="inline-form">
                            <input type="hidden" name="id" value="${nsx.id}">
                            <input type="text" name="tenNhaSanXuat" value="${nsx.tenNhaSanXuat}" required>
                            <input type="text" name="diaChi" value="${nsx.diaChi}">
                            <input type="text" name="soDienThoai" value="${nsx.soDienThoai}">
                            <button type="submit" class="btn btn-sm">Cập nhật</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/admin/nha-san-xuat/xoa" style="display:inline;">
                            <input type="hidden" name="id" value="${nsx.id}">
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

