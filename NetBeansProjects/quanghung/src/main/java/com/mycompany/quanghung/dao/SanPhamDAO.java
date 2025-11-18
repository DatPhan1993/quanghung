package com.mycompany.quanghung.dao;

import com.mycompany.quanghung.entity.SanPham;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class SanPhamDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Transactional
    public void themSanPham(SanPham sanPham) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(sanPham);
    }
    
    @Transactional
    public void capNhatSanPham(SanPham sanPham) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(sanPham);
    }
    
    @Transactional
    public void xoaSanPham(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        SanPham sanPham = session.get(SanPham.class, id);
        if (sanPham != null) {
            session.remove(sanPham);
        }
    }
    
    @Transactional(readOnly = true)
    public SanPham laySanPhamTheoId(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(SanPham.class, id);
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> layTatCaSanPham() {
        Session session = sessionFactory.getCurrentSession();
        Query<SanPham> query = session.createQuery("FROM SanPham", SanPham.class);
        return query.list();
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> laySanPhamTheoLoaiHang(Integer loaiHangId) {
        Session session = sessionFactory.getCurrentSession();
        Query<SanPham> query = session.createQuery(
            "FROM SanPham WHERE loaiHang.id = :loaiHangId", SanPham.class);
        query.setParameter("loaiHangId", loaiHangId);
        return query.list();
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> timKiemSanPham(String tuKhoa) {
        Session session = sessionFactory.getCurrentSession();
        Query<SanPham> query = session.createQuery(
            "FROM SanPham WHERE tenSanPham LIKE :tuKhoa OR moTa LIKE :tuKhoa", SanPham.class);
        query.setParameter("tuKhoa", "%" + tuKhoa + "%");
        return query.list();
    }
}

