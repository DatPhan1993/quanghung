package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.LoaiHang;
import com.mycompany.quanghung.service.LoaiHangService;
import com.mycompany.quanghung.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class TrangChuController {
    
    @Autowired
    private LoaiHangService loaiHangService;
    
    @GetMapping({"/", "/trang-chu"})
    public String trangChu(Model model) {
        try {
            List<LoaiHang> danhSachLoaiHang = loaiHangService.layTatCaLoaiHang();
            model.addAttribute("danhSachLoaiHang", danhSachLoaiHang);
            // Log để debug
            System.out.println("Số loại hàng: " + (danhSachLoaiHang != null ? danhSachLoaiHang.size() : 0));
        } catch (Exception e) {
            // Nếu có lỗi, vẫn hiển thị trang với danh sách rỗng
            e.printStackTrace(); // In ra console để debug
            model.addAttribute("danhSachLoaiHang", java.util.Collections.emptyList());
            model.addAttribute("loi", "Không thể tải danh sách loại hàng: " + e.getMessage() + " - " + e.getClass().getName());
        }
        return "trang-chu";
    }
}

