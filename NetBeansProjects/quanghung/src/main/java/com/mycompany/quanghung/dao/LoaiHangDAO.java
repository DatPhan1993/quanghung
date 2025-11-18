package com.mycompany.quanghung.dao;

import com.mycompany.quanghung.entity.LoaiHang;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class LoaiHangDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Transactional
    public void themLoaiHang(LoaiHang loaiHang) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(loaiHang);
    }
    
    @Transactional
    public void capNhatLoaiHang(LoaiHang loaiHang) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(loaiHang);
    }
    
    @Transactional
    public void xoaLoaiHang(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        LoaiHang loaiHang = session.get(LoaiHang.class, id);
        if (loaiHang != null) {
            session.remove(loaiHang);
        }
    }
    
    @Transactional(readOnly = true)
    public LoaiHang layLoaiHangTheoId(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(LoaiHang.class, id);
    }
    
    @Transactional(readOnly = true)
    public List<LoaiHang> layTatCaLoaiHang() {
        Session session = sessionFactory.getCurrentSession();
        Query<LoaiHang> query = session.createQuery("FROM LoaiHang", LoaiHang.class);
        return query.list();
    }
}

