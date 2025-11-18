package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.NguoiDungDAO;
import com.mycompany.quanghung.entity.NguoiDung;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DangNhapService {
    
    @Autowired
    private NguoiDungDAO nguoiDungDAO;
    
    @Transactional(readOnly = true)
    public NguoiDung xacThucDangNhap(String tenDangNhap, String matKhau) {
        try {
            NguoiDung nguoiDung = nguoiDungDAO.layNguoiDungTheoTenDangNhap(tenDangNhap);
            if (nguoiDung != null && nguoiDung.getMatKhau().equals(matKhau)) {
                return nguoiDung;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Lỗi khi xác thực đăng nhập: " + e.getMessage(), e);
        }
    }
    
    @Transactional
    public void dangKyTaiKhoan(NguoiDung nguoiDung) {
        nguoiDung.setVaiTro("KHACH_HANG");
        nguoiDungDAO.themNguoiDung(nguoiDung);
    }
    
    @Transactional(readOnly = true)
    public boolean kiemTraEmailTonTai(String email) {
        NguoiDung nguoiDung = nguoiDungDAO.layNguoiDungTheoEmail(email);
        return nguoiDung != null;
    }
    
    @Transactional(readOnly = true)
    public boolean kiemTraTenDangNhapTonTai(String tenDangNhap) {
        NguoiDung nguoiDung = nguoiDungDAO.layNguoiDungTheoTenDangNhap(tenDangNhap);
        return nguoiDung != null;
    }
}

