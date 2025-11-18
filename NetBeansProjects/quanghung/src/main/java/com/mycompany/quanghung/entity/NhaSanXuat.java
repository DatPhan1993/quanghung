package com.mycompany.quanghung.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "nha_san_xuat")
public class NhaSanXuat {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "ten_nha_san_xuat", nullable = false, unique = true)
    private String tenNhaSanXuat;
    
    @Column(name = "dia_chi")
    private String diaChi;
    
    @Column(name = "so_dien_thoai")
    private String soDienThoai;
    
    @OneToMany(mappedBy = "nhaSanXuat", cascade = CascadeType.ALL)
    private List<SanPham> danhSachSanPham;
    
    public NhaSanXuat() {
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getTenNhaSanXuat() {
        return tenNhaSanXuat;
    }
    
    public void setTenNhaSanXuat(String tenNhaSanXuat) {
        this.tenNhaSanXuat = tenNhaSanXuat;
    }
    
    public String getDiaChi() {
        return diaChi;
    }
    
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    
    public String getSoDienThoai() {
        return soDienThoai;
    }
    
    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
    
    public List<SanPham> getDanhSachSanPham() {
        return danhSachSanPham;
    }
    
    public void setDanhSachSanPham(List<SanPham> danhSachSanPham) {
        this.danhSachSanPham = danhSachSanPham;
    }
}

