package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.LoaiHangDAO;
import com.mycompany.quanghung.entity.LoaiHang;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LoaiHangService {
    
    @Autowired
    private LoaiHangDAO loaiHangDAO;
    
    @Transactional
    public void themLoaiHang(LoaiHang loaiHang) {
        loaiHangDAO.themLoaiHang(loaiHang);
    }
    
    @Transactional
    public void capNhatLoaiHang(LoaiHang loaiHang) {
        loaiHangDAO.capNhatLoaiHang(loaiHang);
    }
    
    @Transactional
    public void xoaLoaiHang(Integer id) {
        loaiHangDAO.xoaLoaiHang(id);
    }
    
    @Transactional(readOnly = true)
    public LoaiHang layLoaiHangTheoId(Integer id) {
        return loaiHangDAO.layLoaiHangTheoId(id);
    }
    
    @Transactional(readOnly = true)
    public List<LoaiHang> layTatCaLoaiHang() {
        return loaiHangDAO.layTatCaLoaiHang();
    }
}

