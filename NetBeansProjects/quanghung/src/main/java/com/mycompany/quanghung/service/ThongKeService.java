package com.mycompany.quanghung.service;

import com.mycompany.quanghung.dao.ChiTietDonHangDAO;
import com.mycompany.quanghung.dao.DonHangDAO;
import com.mycompany.quanghung.dao.SanPhamDAO;
import com.mycompany.quanghung.entity.SanPham;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ThongKeService {
    
    @Autowired
    private DonHangDAO donHangDAO;
    
    @Autowired
    private ChiTietDonHangDAO chiTietDonHangDAO;
    
    @Autowired
    private SanPhamDAO sanPhamDAO;
    
    @Transactional(readOnly = true)
    public Map<String, Object> layThongKeTongQuan() {
        Map<String, Object> thongKe = new HashMap<>();
        
        thongKe.put("tongDonHang", donHangDAO.layTatCaDonHang().size());
        thongKe.put("donChoXacNhan", donHangDAO.demDonHangTheoTrangThai("CHO_XAC_NHAN"));
        thongKe.put("donDangXuLy", donHangDAO.demDonHangTheoTrangThai("DANG_XU_LY"));
        thongKe.put("donDangGiao", donHangDAO.demDonHangTheoTrangThai("DANG_GIAO"));
        thongKe.put("donHoanThanh", donHangDAO.demDonHangTheoTrangThai("HOAN_THANH"));
        
        // Doanh thu hom nay
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        Date tuNgay = cal.getTime();
        Date denNgay = new Date();
        thongKe.put("doanhThuHomNay", donHangDAO.tinhTongDoanhThuTheoKhoangThoiGian(tuNgay, denNgay));
        
        // Doanh thu thang nay
        cal.set(Calendar.DAY_OF_MONTH, 1);
        tuNgay = cal.getTime();
        thongKe.put("doanhThuThangNay", donHangDAO.tinhTongDoanhThuTheoKhoangThoiGian(tuNgay, denNgay));
        
        // Doanh thu nam nay
        cal.set(Calendar.MONTH, 0);
        tuNgay = cal.getTime();
        thongKe.put("doanhThuNamNay", donHangDAO.tinhTongDoanhThuTheoKhoangThoiGian(tuNgay, denNgay));
        
        return thongKe;
    }
    
    @Transactional(readOnly = true)
    public List<Object[]> laySanPhamBanChay(Integer soLuong) {
        return chiTietDonHangDAO.laySanPhamBanChay(soLuong);
    }
    
    @Transactional(readOnly = true)
    public List<SanPham> laySanPhamTonKhoThap(Integer soLuong) {
        List<SanPham> tatCaSanPham = sanPhamDAO.layTatCaSanPham();
        return tatCaSanPham.stream()
            .filter(sp -> sp.getSoLuong() < soLuong)
            .sorted((a, b) -> a.getSoLuong().compareTo(b.getSoLuong()))
            .toList();
    }
}

