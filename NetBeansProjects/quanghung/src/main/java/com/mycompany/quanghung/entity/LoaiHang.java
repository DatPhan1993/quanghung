package com.mycompany.quanghung.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "loai_hang")
public class LoaiHang {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "ten_loai", nullable = false, unique = true)
    private String tenLoai;
    
    @Column(name = "mo_ta")
    private String moTa;
    
    @OneToMany(mappedBy = "loaiHang", cascade = CascadeType.ALL)
    private List<SanPham> danhSachSanPham;
    
    public LoaiHang() {
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getTenLoai() {
        return tenLoai;
    }
    
    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
    
    public String getMoTa() {
        return moTa;
    }
    
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    
    public List<SanPham> getDanhSachSanPham() {
        return danhSachSanPham;
    }
    
    public void setDanhSachSanPham(List<SanPham> danhSachSanPham) {
        this.danhSachSanPham = danhSachSanPham;
    }
}

