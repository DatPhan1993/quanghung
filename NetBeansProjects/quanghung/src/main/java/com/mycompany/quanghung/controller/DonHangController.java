package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.NguoiDung;
import com.mycompany.quanghung.service.DonHangService;
import com.mycompany.quanghung.service.GioHangService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class DonHangController {
    
    @Autowired
    private DonHangService donHangService;
    
    @GetMapping("/dat-hang")
    public String hienThiTrangDatHang(HttpSession session, Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> gioHang = (Map<Integer, Integer>) session.getAttribute("gioHang");
        if (gioHang == null || gioHang.isEmpty()) {
            return "redirect:/gio-hang";
        }
        
        model.addAttribute("nguoiDung", nguoiDung);
        return "dat-hang";
    }
    
    @PostMapping("/dat-hang")
    public String xuLyDatHang(@RequestParam String diaChiGiaoHang, HttpSession session, Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> gioHang = (Map<Integer, Integer>) session.getAttribute("gioHang");
        if (gioHang == null || gioHang.isEmpty()) {
            return "redirect:/gio-hang";
        }
        
        donHangService.taoDonHang(nguoiDung, gioHang, diaChiGiaoHang);
        session.removeAttribute("gioHang");
        
        model.addAttribute("thanhCong", "Đặt hàng thành công!");
        return "dat-hang-thanh-cong";
    }
    
    @GetMapping("/don-hang")
    public String hienThiLichSuDonHang(HttpSession session, Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        model.addAttribute("danhSachDonHang", donHangService.layDonHangTheoNguoiDung(nguoiDung.getId()));
        return "lich-su-don-hang";
    }
    
    @GetMapping("/don-hang/{id}")
    public String hienThiChiTietDonHang(@PathVariable Integer id, HttpSession session, Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        var donHang = donHangService.layDonHangTheoId(id);
        if (donHang == null || !donHang.getNguoiDung().getId().equals(nguoiDung.getId())) {
            return "redirect:/don-hang";
        }
        
        model.addAttribute("donHang", donHang);
        return "chi-tiet-don-hang";
    }
}

