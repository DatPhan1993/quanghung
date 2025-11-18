package com.mycompany.quanghung.service;

import com.mycompany.quanghung.entity.SanPham;
import com.mycompany.quanghung.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class GioHangService {
    
    @Autowired
    private SanPhamService sanPhamService;
    
    public Map<Integer, Integer> layGioHangTuSession(Map<Integer, Integer> gioHangSession) {
        if (gioHangSession == null) {
            return new HashMap<>();
        }
        return gioHangSession;
    }
    
    public void themSanPhamVaoGioHang(Map<Integer, Integer> gioHang, Integer sanPhamId, Integer soLuong) {
        if (gioHang == null) {
            gioHang = new HashMap<>();
        }
        Integer soLuongHienTai = gioHang.getOrDefault(sanPhamId, 0);
        gioHang.put(sanPhamId, soLuongHienTai + soLuong);
    }
    
    public void capNhatSoLuongSanPham(Map<Integer, Integer> gioHang, Integer sanPhamId, Integer soLuong) {
        if (gioHang != null) {
            if (soLuong > 0) {
                gioHang.put(sanPhamId, soLuong);
            } else {
                gioHang.remove(sanPhamId);
            }
        }
    }
    
    public void xoaSanPhamKhoiGioHang(Map<Integer, Integer> gioHang, Integer sanPhamId) {
        if (gioHang != null) {
            gioHang.remove(sanPhamId);
        }
    }
    
    public BigDecimal tinhTongTien(Map<Integer, Integer> gioHang) {
        BigDecimal tongTien = BigDecimal.ZERO;
        if (gioHang != null) {
            for (Map.Entry<Integer, Integer> entry : gioHang.entrySet()) {
                SanPham sanPham = sanPhamService.laySanPhamTheoId(entry.getKey());
                if (sanPham != null) {
                    BigDecimal thanhTien = sanPham.getGia().multiply(BigDecimal.valueOf(entry.getValue()));
                    tongTien = tongTien.add(thanhTien);
                }
            }
        }
        return tongTien;
    }
    
    public int demSoLuongSanPham(Map<Integer, Integer> gioHang) {
        if (gioHang == null) {
            return 0;
        }
        return gioHang.values().stream().mapToInt(Integer::intValue).sum();
    }
}

