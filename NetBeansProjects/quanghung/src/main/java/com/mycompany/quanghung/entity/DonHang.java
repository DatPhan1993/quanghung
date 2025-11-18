package com.mycompany.quanghung.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "don_hang")
public class DonHang {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "ngay_dat", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayDat;
    
    @Column(name = "tong_tien", nullable = false)
    private BigDecimal tongTien;
    
    @Column(name = "trang_thai", nullable = false)
    private String trangThai; // CHO_XAC_NHAN, DANG_XU_LY, DANG_GIAO, HOAN_THANH, HUY
    
    @Column(name = "dia_chi_giao_hang")
    private String diaChiGiaoHang;
    
    @ManyToOne
    @JoinColumn(name = "nguoi_dung_id", nullable = false)
    private NguoiDung nguoiDung;
    
    @OneToMany(mappedBy = "donHang", cascade = CascadeType.ALL)
    private List<ChiTietDonHang> danhSachChiTietDonHang;
    
    public DonHang() {
        this.ngayDat = new Date();
        this.trangThai = "CHO_XAC_NHAN";
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Date getNgayDat() {
        return ngayDat;
    }
    
    public void setNgayDat(Date ngayDat) {
        this.ngayDat = ngayDat;
    }
    
    public BigDecimal getTongTien() {
        return tongTien;
    }
    
    public void setTongTien(BigDecimal tongTien) {
        this.tongTien = tongTien;
    }
    
    public String getTrangThai() {
        return trangThai;
    }
    
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    
    public String getDiaChiGiaoHang() {
        return diaChiGiaoHang;
    }
    
    public void setDiaChiGiaoHang(String diaChiGiaoHang) {
        this.diaChiGiaoHang = diaChiGiaoHang;
    }
    
    public NguoiDung getNguoiDung() {
        return nguoiDung;
    }
    
    public void setNguoiDung(NguoiDung nguoiDung) {
        this.nguoiDung = nguoiDung;
    }
    
    public List<ChiTietDonHang> getDanhSachChiTietDonHang() {
        return danhSachChiTietDonHang;
    }
    
    public void setDanhSachChiTietDonHang(List<ChiTietDonHang> danhSachChiTietDonHang) {
        this.danhSachChiTietDonHang = danhSachChiTietDonHang;
    }
}

