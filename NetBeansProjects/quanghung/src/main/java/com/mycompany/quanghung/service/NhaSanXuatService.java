package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.NhaSanXuatDAO;
import com.mycompany.quanghung.entity.NhaSanXuat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NhaSanXuatService {
    
    @Autowired
    private NhaSanXuatDAO nhaSanXuatDAO;
    
    @Transactional
    public void themNhaSanXuat(NhaSanXuat nhaSanXuat) {
        nhaSanXuatDAO.themNhaSanXuat(nhaSanXuat);
    }
    
    @Transactional
    public void capNhatNhaSanXuat(NhaSanXuat nhaSanXuat) {
        nhaSanXuatDAO.capNhatNhaSanXuat(nhaSanXuat);
    }
    
    @Transactional
    public void xoaNhaSanXuat(Integer id) {
        nhaSanXuatDAO.xoaNhaSanXuat(id);
    }
    
    @Transactional(readOnly = true)
    public NhaSanXuat layNhaSanXuatTheoId(Integer id) {
        return nhaSanXuatDAO.layNhaSanXuatTheoId(id);
    }
    
    @Transactional(readOnly = true)
    public List<NhaSanXuat> layTatCaNhaSanXuat() {
        return nhaSanXuatDAO.layTatCaNhaSanXuat();
    }
}

