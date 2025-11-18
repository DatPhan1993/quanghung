package com.mycompany.quanghung.dao;

import com.mycompany.quanghung.entity.NguoiDung;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class NguoiDungDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Transactional
    public void themNguoiDung(NguoiDung nguoiDung) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(nguoiDung);
    }
    
    @Transactional
    public void capNhatNguoiDung(NguoiDung nguoiDung) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(nguoiDung);
    }
    
    @Transactional(readOnly = true)
    public NguoiDung layNguoiDungTheoId(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(NguoiDung.class, id);
    }
    
    @Transactional(readOnly = true)
    public NguoiDung layNguoiDungTheoTenDangNhap(String tenDangNhap) {
        Session session = sessionFactory.getCurrentSession();
        try {
            Query<NguoiDung> query = session.createQuery(
                "FROM NguoiDung WHERE tenDangNhap = :tenDangNhap", NguoiDung.class);
            query.setParameter("tenDangNhap", tenDangNhap);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Lỗi khi lấy người dùng: " + e.getMessage(), e);
        }
    }
    
    @Transactional(readOnly = true)
    public NguoiDung layNguoiDungTheoEmail(String email) {
        Session session = sessionFactory.getCurrentSession();
        Query<NguoiDung> query = session.createQuery(
            "FROM NguoiDung WHERE email = :email", NguoiDung.class);
        query.setParameter("email", email);
        return query.uniqueResult();
    }
    
    @Transactional(readOnly = true)
    public List<NguoiDung> layTatCaNguoiDung() {
        Session session = sessionFactory.getCurrentSession();
        Query<NguoiDung> query = session.createQuery("FROM NguoiDung", NguoiDung.class);
        return query.list();
    }
}

