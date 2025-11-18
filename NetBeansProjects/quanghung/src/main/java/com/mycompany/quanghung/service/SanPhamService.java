package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.SanPhamDAO;
import com.mycompany.quanghung.entity.SanPham;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SanPhamService {
    
    @Autowired
    private SanPhamDAO sanPhamDAO;
    
    @Transactional
    public void themSanPham(SanPham sanPham) {
        sanPhamDAO.themSanPham(sanPham);
    }
    
    @Transactional
    public void capNhatSanPham(SanPham sanPham) {
        sanPhamDAO.capNhatSanPham(sanPham);
    }
    
    @Transactional
    public void xoaSanPham(Integer id) {
        sanPhamDAO.xoaSanPham(id);
    }
    
    @Transactional(readOnly = true)
    public SanPham laySanPhamTheoId(Integer id) {
        return sanPhamDAO.laySanPhamTheoId(id);
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> layTatCaSanPham() {
        return sanPhamDAO.layTatCaSanPham();
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> laySanPhamTheoLoaiHang(Integer loaiHangId) {
        return sanPhamDAO.laySanPhamTheoLoaiHang(loaiHangId);
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> timKiemSanPham(String tuKhoa) {
        return sanPhamDAO.timKiemSanPham(tuKhoa);
    }
}

