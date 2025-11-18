package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.service.LoaiHangService;
import com.mycompany.quanghung.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {
    
    @Autowired
    private LoaiHangService loaiHangService;
    
    @Autowired
    private SanPhamService sanPhamService;
    
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        StringBuilder result = new StringBuilder();
        result.append("<html><head><meta charset='UTF-8'></head><body>");
        result.append("<h2>Spring MVC is working!</h2>");
        result.append("<p>Context path: /quanghung123</p><hr/>");
        
        try {
            int soLoaiHang = loaiHangService.layTatCaLoaiHang().size();
            result.append("<p><strong>Số loại hàng:</strong> ").append(soLoaiHang).append("</p>");
        } catch (Exception e) {
            result.append("<p style='color:red;'><strong>Lỗi khi lấy loại hàng:</strong> ").append(e.getMessage()).append("</p>");
            result.append("<p><strong>Exception:</strong> ").append(e.getClass().getName()).append("</p>");
            e.printStackTrace();
        }
        
        try {
            int soSanPham = sanPhamService.layTatCaSanPham().size();
            result.append("<p><strong>Số sản phẩm:</strong> ").append(soSanPham).append("</p>");
        } catch (Exception e) {
            result.append("<p style='color:red;'><strong>Lỗi khi lấy sản phẩm:</strong> ").append(e.getMessage()).append("</p>");
            result.append("<p><strong>Exception:</strong> ").append(e.getClass().getName()).append("</p>");
            e.printStackTrace();
        }
        
        result.append("<hr/><p><strong>Hướng dẫn:</strong></p>");
        result.append("<ul>");
        result.append("<li>Nếu số loại hàng = 0: Database chưa có dữ liệu, chạy script SQL: src/main/resources/init-database.sql</li>");
        result.append("<li>Nếu có lỗi: Kiểm tra MySQL đang chạy và database 'banvanphongpham' đã được tạo</li>");
        result.append("<li>Xem logs của Tomcat để biết lỗi chi tiết</li>");
        result.append("</ul>");
        result.append("</body></html>");
        
        return result.toString();
    }
}
