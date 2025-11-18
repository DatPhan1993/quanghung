package com.mycompany.quanghung.dao;

import com.mycompany.quanghung.entity.DonHang;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class DonHangDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Transactional
    public void themDonHang(DonHang donHang) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(donHang);
    }
    
    @Transactional
    public void capNhatDonHang(DonHang donHang) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(donHang);
    }
    
    @Transactional(readOnly = true)
    public DonHang layDonHangTheoId(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(DonHang.class, id);
    }
    
    @Transactional(readOnly = true)
    public List<DonHang> layTatCaDonHang() {
        Session session = sessionFactory.getCurrentSession();
        Query<DonHang> query = session.createQuery("FROM DonHang ORDER BY ngayDat DESC", DonHang.class);
        return query.list();
    }
    
    @Transactional(readOnly = true)
    public List<DonHang> layDonHangTheoNguoiDung(Integer nguoiDungId) {
        Session session = sessionFactory.getCurrentSession();
        Query<DonHang> query = session.createQuery(
            "FROM DonHang WHERE nguoiDung.id = :nguoiDungId ORDER BY ngayDat DESC", DonHang.class);
        query.setParameter("nguoiDungId", nguoiDungId);
        return query.list();
    }
    
    @Transactional(readOnly = true)
    public List<DonHang> layDonHangTheoTrangThai(String trangThai) {
        Session session = sessionFactory.getCurrentSession();
        Query<DonHang> query = session.createQuery(
            "FROM DonHang WHERE trangThai = :trangThai ORDER BY ngayDat DESC", DonHang.class);
        query.setParameter("trangThai", trangThai);
        return query.list();
    }
    
    @Transactional(readOnly = true)
    public Long demDonHangTheoTrangThai(String trangThai) {
        Session session = sessionFactory.getCurrentSession();
        Query<Long> query = session.createQuery(
            "SELECT COUNT(*) FROM DonHang WHERE trangThai = :trangThai", Long.class);
        query.setParameter("trangThai", trangThai);
        return query.uniqueResult();
    }
    
    @Transactional(readOnly = true)
    public Double tinhTongDoanhThuTheoKhoangThoiGian(Date tuNgay, Date denNgay) {
        Session session = sessionFactory.getCurrentSession();
        Query<Double> query = session.createQuery(
            "SELECT SUM(tongTien) FROM DonHang WHERE ngayDat BETWEEN :tuNgay AND :denNgay AND trangThai = 'HOAN_THANH'", Double.class);
        query.setParameter("tuNgay", tuNgay);
        query.setParameter("denNgay", denNgay);
        Double result = query.uniqueResult();
        return result != null ? result : 0.0;
    }
}

