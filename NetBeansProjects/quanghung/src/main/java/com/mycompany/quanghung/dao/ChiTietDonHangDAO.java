package com.mycompany.quanghung.dao;

import com.mycompany.quanghung.entity.ChiTietDonHang;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class ChiTietDonHangDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Transactional
    public void themChiTietDonHang(ChiTietDonHang chiTietDonHang) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(chiTietDonHang);
    }
    
    @Transactional(readOnly = true)
    public List<ChiTietDonHang> layChiTietDonHangTheoDonHang(Integer donHangId) {
        Session session = sessionFactory.getCurrentSession();
        Query<ChiTietDonHang> query = session.createQuery(
            "FROM ChiTietDonHang WHERE donHang.id = :donHangId", ChiTietDonHang.class);
        query.setParameter("donHangId", donHangId);
        return query.list();
    }
    
    @Transactional(readOnly = true)
    public List<Object[]> laySanPhamBanChay(Integer soLuong) {
        Session session = sessionFactory.getCurrentSession();
        Query<Object[]> query = session.createQuery(
            "SELECT ctdh.sanPham, SUM(ctdh.soLuong) as tongSoLuong " +
            "FROM ChiTietDonHang ctdh " +
            "JOIN ctdh.donHang dh " +
            "WHERE dh.trangThai = 'HOAN_THANH' " +
            "GROUP BY ctdh.sanPham " +
            "ORDER BY tongSoLuong DESC", Object[].class);
        query.setMaxResults(soLuong);
        return query.list();
    }
}

