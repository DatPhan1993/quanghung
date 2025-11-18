package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.ChiTietDonHangDAO;
import com.mycompany.quanghung.dao.DonHangDAO;
import com.mycompany.quanghung.dao.SanPhamDAO;
import com.mycompany.quanghung.entity.ChiTietDonHang;
import com.mycompany.quanghung.entity.DonHang;
import com.mycompany.quanghung.entity.NguoiDung;
import com.mycompany.quanghung.entity.SanPham;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class DonHangService {
    
    @Autowired
    private DonHangDAO donHangDAO;
    
    @Autowired
    private ChiTietDonHangDAO chiTietDonHangDAO;
    
    @Autowired
    private SanPhamDAO sanPhamDAO;
    
    @Transactional
    public DonHang taoDonHang(NguoiDung nguoiDung, Map<Integer, Integer> gioHang, String diaChiGiaoHang) {
        DonHang donHang = new DonHang();
        donHang.setNguoiDung(nguoiDung);
        donHang.setDiaChiGiaoHang(diaChiGiaoHang);
        donHang.setNgayDat(new Date());
        donHang.setTrangThai("CHO_XAC_NHAN");
        
        BigDecimal tongTien = BigDecimal.ZERO;
        
        // Tinh tong tien va cap nhat so luong san pham
        for (Map.Entry<Integer, Integer> entry : gioHang.entrySet()) {
            SanPham sanPham = sanPhamDAO.laySanPhamTheoId(entry.getKey());
            if (sanPham != null && sanPham.getSoLuong() >= entry.getValue()) {
                BigDecimal thanhTien = sanPham.getGia().multiply(BigDecimal.valueOf(entry.getValue()));
                tongTien = tongTien.add(thanhTien);
                
                // Cap nhat so luong san pham
                sanPham.setSoLuong(sanPham.getSoLuong() - entry.getValue());
                sanPhamDAO.capNhatSanPham(sanPham);
            }
        }
        
        donHang.setTongTien(tongTien);
        donHangDAO.themDonHang(donHang);
        
        // Luu chi tiet don hang (su dung gia ban luc dat hang)
        for (Map.Entry<Integer, Integer> entry : gioHang.entrySet()) {
            SanPham sanPham = sanPhamDAO.laySanPhamTheoId(entry.getKey());
            if (sanPham != null) {
                // Lay lai san pham de co gia chinh xac
                SanPham sanPhamGoc = sanPhamDAO.laySanPhamTheoId(entry.getKey());
                ChiTietDonHang chiTiet = new ChiTietDonHang();
                chiTiet.setDonHang(donHang);
                chiTiet.setSanPham(sanPhamGoc);
                chiTiet.setSoLuong(entry.getValue());
                chiTiet.setDonGia(sanPhamGoc.getGia());
                chiTiet.setThanhTien(sanPhamGoc.getGia().multiply(BigDecimal.valueOf(entry.getValue())));
                chiTietDonHangDAO.themChiTietDonHang(chiTiet);
            }
        }
        
        return donHang;
    }
    
    @Transactional
    public void capNhatTrangThaiDonHang(Integer donHangId, String trangThai) {
        DonHang donHang = donHangDAO.layDonHangTheoId(donHangId);
        if (donHang != null) {
            donHang.setTrangThai(trangThai);
            donHangDAO.capNhatDonHang(donHang);
        }
    }
    
    @Transactional(readOnly = true)
    public DonHang layDonHangTheoId(Integer id) {
        return donHangDAO.layDonHangTheoId(id);
    }
    
    @Transactional(readOnly = true)
    public List<DonHang> layTatCaDonHang() {
        return donHangDAO.layTatCaDonHang();
    }
    
    @Transactional(readOnly = true)
    public List<DonHang> layDonHangTheoNguoiDung(Integer nguoiDungId) {
        return donHangDAO.layDonHangTheoNguoiDung(nguoiDungId);
    }
    
    @Transactional(readOnly = true)
    public List<DonHang> layDonHangTheoTrangThai(String trangThai) {
        return donHangDAO.layDonHangTheoTrangThai(trangThai);
    }
}

