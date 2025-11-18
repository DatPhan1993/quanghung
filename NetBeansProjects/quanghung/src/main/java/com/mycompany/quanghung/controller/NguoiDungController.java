package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.NguoiDung;
import com.mycompany.quanghung.service.NguoiDungService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NguoiDungController {
    
    @Autowired
    private NguoiDungService nguoiDungService;
    
    @GetMapping("/thong-tin-ca-nhan")
    public String hienThiThongTinCaNhan(HttpSession session, Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        nguoiDung = nguoiDungService.layNguoiDungTheoId(nguoiDung.getId());
        model.addAttribute("nguoiDung", nguoiDung);
        return "thong-tin-ca-nhan";
    }
    
    @PostMapping("/thong-tin-ca-nhan")
    public String capNhatThongTinCaNhan(@RequestParam String hoTen,
                                       @RequestParam String email,
                                       @RequestParam String soDienThoai,
                                       @RequestParam String diaChiGiaoHang,
                                       HttpSession session,
                                       Model model) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        if (nguoiDung == null) {
            return "redirect:/dang-nhap";
        }
        
        nguoiDung = nguoiDungService.layNguoiDungTheoId(nguoiDung.getId());
        nguoiDung.setHoTen(hoTen);
        nguoiDung.setEmail(email);
        nguoiDung.setSoDienThoai(soDienThoai);
        nguoiDung.setDiaChiGiaoHang(diaChiGiaoHang);
        
        nguoiDungService.capNhatNguoiDung(nguoiDung);
        session.setAttribute("nguoiDung", nguoiDung);
        
        model.addAttribute("thanhCong", "Cập nhật thông tin thành công!");
        model.addAttribute("nguoiDung", nguoiDung);
        return "thong-tin-ca-nhan";
    }
}

