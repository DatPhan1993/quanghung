package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.SanPham;
import com.mycompany.quanghung.service.LoaiHangService;
import com.mycompany.quanghung.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SanPhamController {
    
    @Autowired
    private SanPhamService sanPhamService;
    
    @Autowired
    private LoaiHangService loaiHangService;
    
    @GetMapping("/san-pham")
    public String hienThiDanhSachSanPham(@RequestParam(required = false) Integer loaiHangId,
                                        @RequestParam(required = false) String tuKhoa,
                                        Model model) {
        try {
            List<SanPham> danhSachSanPham;
            
            if (loaiHangId != null) {
                danhSachSanPham = sanPhamService.laySanPhamTheoLoaiHang(loaiHangId);
                model.addAttribute("loaiHangId", loaiHangId);
            } else if (tuKhoa != null && !tuKhoa.isEmpty()) {
                danhSachSanPham = sanPhamService.timKiemSanPham(tuKhoa);
                model.addAttribute("tuKhoa", tuKhoa);
            } else {
                danhSachSanPham = sanPhamService.layTatCaSanPham();
            }
            
            model.addAttribute("danhSachSanPham", danhSachSanPham);
            model.addAttribute("danhSachLoaiHang", loaiHangService.layTatCaLoaiHang());
        } catch (Exception e) {
            e.printStackTrace(); // In ra console để debug
            model.addAttribute("danhSachSanPham", java.util.Collections.emptyList());
            model.addAttribute("danhSachLoaiHang", java.util.Collections.emptyList());
            model.addAttribute("loi", "Lỗi khi tải danh sách sản phẩm: " + e.getMessage() + " - " + e.getClass().getName());
        }
        return "danh-sach-san-pham";
    }
    
    @GetMapping("/san-pham/{id}")
    public String hienThiChiTietSanPham(@PathVariable Integer id, Model model) {
        SanPham sanPham = sanPhamService.laySanPhamTheoId(id);
        if (sanPham == null) {
            return "redirect:/san-pham";
        }
        model.addAttribute("sanPham", sanPham);
        return "chi-tiet-san-pham";
    }
}

