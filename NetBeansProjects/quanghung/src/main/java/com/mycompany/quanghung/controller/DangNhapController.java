package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.NguoiDung;
import com.mycompany.quanghung.service.DangNhapService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DangNhapController {
    
    @Autowired
    private DangNhapService dangNhapService;
    
    @GetMapping("/dang-nhap")
    public String hienThiTrangDangNhap() {
        return "dang-nhap";
    }
    
    @PostMapping("/dang-nhap")
    public String xuLyDangNhap(@RequestParam String tenDangNhap,
                               @RequestParam String matKhau,
                               HttpSession session,
                               Model model) {
        try {
            NguoiDung nguoiDung = dangNhapService.xacThucDangNhap(tenDangNhap, matKhau);
            
            if (nguoiDung != null) {
                session.setAttribute("nguoiDung", nguoiDung);
                if ("ADMIN".equals(nguoiDung.getVaiTro())) {
                    return "redirect:/admin/trang-chu";
                } else {
                    return "redirect:/trang-chu";
                }
            } else {
                model.addAttribute("loi", "Tên đăng nhập hoặc mật khẩu không đúng!");
                return "dang-nhap";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("loi", "Lỗi khi đăng nhập: " + e.getMessage());
            return "dang-nhap";
        }
    }
    
    @GetMapping("/dang-xuat")
    public String dangXuat(HttpSession session) {
        session.invalidate();
        return "redirect:/trang-chu";
    }
    
    @GetMapping("/dang-ky")
    public String hienThiTrangDangKy() {
        return "dang-ky";
    }
    
    @PostMapping("/dang-ky")
    public String xuLyDangKy(@RequestParam String hoTen,
                            @RequestParam String email,
                            @RequestParam String soDienThoai,
                            @RequestParam String tenDangNhap,
                            @RequestParam String matKhau,
                            @RequestParam String diaChiGiaoHang,
                            Model model) {
        
        if (dangNhapService.kiemTraEmailTonTai(email)) {
            model.addAttribute("loi", "Email đã tồn tại!");
            return "dang-ky";
        }
        
        if (dangNhapService.kiemTraTenDangNhapTonTai(tenDangNhap)) {
            model.addAttribute("loi", "Tên đăng nhập đã tồn tại!");
            return "dang-ky";
        }
        
        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setHoTen(hoTen);
        nguoiDung.setEmail(email);
        nguoiDung.setSoDienThoai(soDienThoai);
        nguoiDung.setTenDangNhap(tenDangNhap);
        nguoiDung.setMatKhau(matKhau);
        nguoiDung.setDiaChiGiaoHang(diaChiGiaoHang);
        
        dangNhapService.dangKyTaiKhoan(nguoiDung);
        model.addAttribute("thanhCong", "Đăng ký thành công! Vui lòng đăng nhập.");
        return "dang-nhap";
    }
}

