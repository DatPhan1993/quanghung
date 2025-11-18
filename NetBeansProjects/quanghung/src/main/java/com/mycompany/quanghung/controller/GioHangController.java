package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.NguoiDung;
import com.mycompany.quanghung.entity.SanPham;
import com.mycompany.quanghung.service.GioHangService;
import com.mycompany.quanghung.service.SanPhamService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Controller
public class GioHangController {
    
    @Autowired
    private GioHangService gioHangService;
    
    @Autowired
    private SanPhamService sanPhamService;
    
    @GetMapping("/gio-hang")
    public String hienThiGioHang(HttpSession session, Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> gioHang = (Map<Integer, Integer>) session.getAttribute("gioHang");
        gioHang = gioHangService.layGioHangTuSession(gioHang);
        
        Map<SanPham, Integer> chiTietGioHang = new HashMap<>();
        BigDecimal tongTien = BigDecimal.ZERO;
        
        for (Map.Entry<Integer, Integer> entry : gioHang.entrySet()) {
            SanPham sanPham = sanPhamService.laySanPhamTheoId(entry.getKey());
            if (sanPham != null) {
                chiTietGioHang.put(sanPham, entry.getValue());
                tongTien = tongTien.add(sanPham.getGia().multiply(BigDecimal.valueOf(entry.getValue())));
            }
        }
        
        model.addAttribute("chiTietGioHang", chiTietGioHang);
        model.addAttribute("tongTien", tongTien);
        return "gio-hang";
    }
    
    @PostMapping("/gio-hang/them")
    public String themVaoGioHang(@RequestParam Integer sanPhamId,
                                @RequestParam(defaultValue = "1") Integer soLuong,
                                HttpSession session) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> gioHang = (Map<Integer, Integer>) session.getAttribute("gioHang");
        if (gioHang == null) {
            gioHang = new HashMap<>();
        }
        
        gioHangService.themSanPhamVaoGioHang(gioHang, sanPhamId, soLuong);
        session.setAttribute("gioHang", gioHang);
        
        return "redirect:/gio-hang";
    }
    
    @PostMapping("/gio-hang/cap-nhat")
    public String capNhatGioHang(@RequestParam Integer sanPhamId,
                                @RequestParam Integer soLuong,
                                HttpSession session) {
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> gioHang = (Map<Integer, Integer>) session.getAttribute("gioHang");
        if (gioHang != null) {
            gioHangService.capNhatSoLuongSanPham(gioHang, sanPhamId, soLuong);
            session.setAttribute("gioHang", gioHang);
        }
        return "redirect:/gio-hang";
    }
    
    @PostMapping("/gio-hang/xoa")
    public String xoaKhoiGioHang(@RequestParam Integer sanPhamId, HttpSession session) {
        @SuppressWarnings("unchecked")
        Map<Integer, Integer> gioHang = (Map<Integer, Integer>) session.getAttribute("gioHang");
        if (gioHang != null) {
            gioHangService.xoaSanPhamKhoiGioHang(gioHang, sanPhamId);
            session.setAttribute("gioHang", gioHang);
        }
        return "redirect:/gio-hang";
    }
}

