package com.mycompany.quanghung.dao;

import com.mycompany.quanghung.entity.NhaSanXuat;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class NhaSanXuatDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Transactional
    public void themNhaSanXuat(NhaSanXuat nhaSanXuat) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(nhaSanXuat);
    }
    
    @Transactional
    public void capNhatNhaSanXuat(NhaSanXuat nhaSanXuat) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(nhaSanXuat);
    }
    
    @Transactional
    public void xoaNhaSanXuat(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        NhaSanXuat nhaSanXuat = session.get(NhaSanXuat.class, id);
        if (nhaSanXuat != null) {
            session.remove(nhaSanXuat);
        }
    }
    
    @Transactional(readOnly = true)
    public NhaSanXuat layNhaSanXuatTheoId(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(NhaSanXuat.class, id);
    }
    
    @Transactional(readOnly = true)
    public List<NhaSanXuat> layTatCaNhaSanXuat() {
        Session session = sessionFactory.getCurrentSession();
        Query<NhaSanXuat> query = session.createQuery("FROM NhaSanXuat", NhaSanXuat.class);
        return query.list();
    }
}

