package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.NguoiDungDAO;
import com.mycompany.quanghung.entity.NguoiDung;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NguoiDungService {
    
    @Autowired
    private NguoiDungDAO nguoiDungDAO;
    
    @Transactional
    public void capNhatNguoiDung(NguoiDung nguoiDung) {
        nguoiDungDAO.capNhatNguoiDung(nguoiDung);
    }
    
    @Transactional(readOnly = true)
    public NguoiDung layNguoiDungTheoId(Integer id) {
        return nguoiDungDAO.layNguoiDungTheoId(id);
    }
    
    @Transactional(readOnly = true)
    public List<NguoiDung> layTatCaNguoiDung() {
        return nguoiDungDAO.layTatCaNguoiDung();
    }
}

