package com.mycompany.quanghung.controller;

import com.mycompany.quanghung.entity.*;
import com.mycompany.quanghung.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private SanPhamService sanPhamService;
    
    @Autowired
    private LoaiHangService loaiHangService;
    
    @Autowired
    private NhaSanXuatService nhaSanXuatService;
    
    @Autowired
    private DonHangService donHangService;
    
    @Autowired
    private ThongKeService thongKeService;
    
    private String getUploadDir() {
        // Thử lấy đường dẫn từ user.dir trước
        String baseDir = System.getProperty("user.dir");
        String uploadPath = baseDir + "/src/main/webapp/resources/images/";
        
        // Kiểm tra xem thư mục có tồn tại không, nếu không thì thử đường dẫn khác
        Path path = Paths.get(uploadPath);
        if (!Files.exists(path)) {
            // Thử đường dẫn tuyệt đối từ workspace
            uploadPath = "/Users/admin/NetBeansProjects/quanghung/src/main/webapp/resources/images/";
        }
        return uploadPath;
    }
    
    private boolean kiemTraAdmin(HttpSession session) {
        NguoiDung nguoiDung = (NguoiDung) session.getAttribute("nguoiDung");
        return nguoiDung != null && "ADMIN".equals(nguoiDung.getVaiTro());
    }
    
    private String redirectDangNhap() {
        return "redirect:/dang-nhap";
    }
    
    @GetMapping("/trang-chu")
    public String trangChuAdmin(HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        Map<String, Object> thongKe = thongKeService.layThongKeTongQuan();
        model.addAttribute("thongKe", thongKe);
        return "admin/trang-chu";
    }
    
    // Quản lý sản phẩm
    @GetMapping("/san-pham")
    public String quanLySanPham(HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        model.addAttribute("danhSachSanPham", sanPhamService.layTatCaSanPham());
        model.addAttribute("danhSachLoaiHang", loaiHangService.layTatCaLoaiHang());
        model.addAttribute("danhSachNhaSanXuat", nhaSanXuatService.layTatCaNhaSanXuat());
        return "admin/quan-ly-san-pham";
    }
    
    @PostMapping("/san-pham/them")
    public String themSanPham(@RequestParam String tenSanPham,
                              @RequestParam String maSanPham,
                              @RequestParam BigDecimal gia,
                              @RequestParam Integer soLuong,
                              @RequestParam(required = false) String moTa,
                              @RequestParam Integer loaiHangId,
                              @RequestParam(required = false) Integer nhaSanXuatId,
                              @RequestParam(required = false) MultipartFile hinhAnh,
                              HttpSession session) throws IOException {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        SanPham sanPham = new SanPham();
        sanPham.setTenSanPham(tenSanPham);
        sanPham.setMaSanPham(maSanPham);
        sanPham.setGia(gia);
        sanPham.setSoLuong(soLuong);
        sanPham.setMoTa(moTa);
        sanPham.setLoaiHang(loaiHangService.layLoaiHangTheoId(loaiHangId));
        
        if (nhaSanXuatId != null) {
            sanPham.setNhaSanXuat(nhaSanXuatService.layNhaSanXuatTheoId(nhaSanXuatId));
        }
        
        if (hinhAnh != null && !hinhAnh.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + hinhAnh.getOriginalFilename();
            String uploadDir = getUploadDir();
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Files.write(Paths.get(uploadDir + fileName), hinhAnh.getBytes());
            sanPham.setHinhAnh("/resources/images/" + fileName);
        } else if (sanPham.getHinhAnh() == null || sanPham.getHinhAnh().isEmpty()) {
            // Nếu không có ảnh, đặt placeholder
            sanPham.setHinhAnh("/resources/images/placeholder.jpg");
        }
        
        try {
            // Kiểm tra mã sản phẩm đã tồn tại chưa
            List<SanPham> sanPhamTrung = sanPhamService.layTatCaSanPham().stream()
                .filter(sp -> sp.getMaSanPham().equals(maSanPham))
                .collect(java.util.stream.Collectors.toList());
            
            if (!sanPhamTrung.isEmpty()) {
                return "redirect:/admin/san-pham?loi=MaSanPhamDaTonTai";
            }
            
            sanPhamService.themSanPham(sanPham);
            return "redirect:/admin/san-pham?thanhCong=ThemThanhCong";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/admin/san-pham?loi=LoiKhiThem";
        }
    }
    
    @GetMapping("/san-pham/sua/{id}")
    public String hienThiTrangSuaSanPham(@PathVariable Integer id, HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        SanPham sanPham = sanPhamService.laySanPhamTheoId(id);
        if (sanPham == null) {
            return "redirect:/admin/san-pham?loi=SanPhamKhongTonTai";
        }
        
        model.addAttribute("sanPham", sanPham);
        model.addAttribute("danhSachLoaiHang", loaiHangService.layTatCaLoaiHang());
        model.addAttribute("danhSachNhaSanXuat", nhaSanXuatService.layTatCaNhaSanXuat());
        return "admin/sua-san-pham";
    }
    
    @PostMapping("/san-pham/cap-nhat")
    public String capNhatSanPham(@RequestParam Integer id,
                                 @RequestParam String tenSanPham,
                                 @RequestParam String maSanPham,
                                 @RequestParam BigDecimal gia,
                                 @RequestParam Integer soLuong,
                                 @RequestParam(required = false) String moTa,
                                 @RequestParam Integer loaiHangId,
                                 @RequestParam(required = false) Integer nhaSanXuatId,
                                 @RequestParam(required = false) MultipartFile hinhAnh,
                                 HttpSession session) throws IOException {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        try {
            SanPham sanPham = sanPhamService.laySanPhamTheoId(id);
            if (sanPham == null) {
                return "redirect:/admin/san-pham?loi=SanPhamKhongTonTai";
            }
            
            // Kiểm tra mã sản phẩm đã tồn tại chưa (trừ sản phẩm hiện tại)
            List<SanPham> sanPhamTrung = sanPhamService.layTatCaSanPham().stream()
                .filter(sp -> sp.getMaSanPham().equals(maSanPham) && !sp.getId().equals(id))
                .collect(java.util.stream.Collectors.toList());
            
            if (!sanPhamTrung.isEmpty()) {
                return "redirect:/admin/san-pham/sua/" + id + "?loi=MaSanPhamDaTonTai";
            }
            
            sanPham.setTenSanPham(tenSanPham);
            sanPham.setMaSanPham(maSanPham);
            sanPham.setGia(gia);
            sanPham.setSoLuong(soLuong);
            sanPham.setMoTa(moTa);
            sanPham.setLoaiHang(loaiHangService.layLoaiHangTheoId(loaiHangId));
            
            if (nhaSanXuatId != null && nhaSanXuatId > 0) {
                sanPham.setNhaSanXuat(nhaSanXuatService.layNhaSanXuatTheoId(nhaSanXuatId));
            } else {
                sanPham.setNhaSanXuat(null);
            }
            
            if (hinhAnh != null && !hinhAnh.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + hinhAnh.getOriginalFilename();
                String uploadDir = getUploadDir();
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                Files.write(Paths.get(uploadDir + fileName), hinhAnh.getBytes());
                sanPham.setHinhAnh("/resources/images/" + fileName);
            }
            
            sanPhamService.capNhatSanPham(sanPham);
            return "redirect:/admin/san-pham?thanhCong=CapNhatThanhCong";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/admin/san-pham/sua/" + id + "?loi=LoiKhiCapNhat";
        }
    }
    
    @PostMapping("/san-pham/xoa")
    public String xoaSanPham(@RequestParam Integer id, HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        try {
            SanPham sanPham = sanPhamService.laySanPhamTheoId(id);
            if (sanPham == null) {
                return "redirect:/admin/san-pham?loi=SanPhamKhongTonTai";
            }
            
            // Kiểm tra xem sản phẩm có trong đơn hàng nào không
            // (Có thể thêm logic kiểm tra sau)
            
            sanPhamService.xoaSanPham(id);
            return "redirect:/admin/san-pham?thanhCong=XoaThanhCong";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/admin/san-pham?loi=LoiKhiXoa";
        }
    }
    
    // Quản lý loại hàng
    @GetMapping("/loai-hang")
    public String quanLyLoaiHang(HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        model.addAttribute("danhSachLoaiHang", loaiHangService.layTatCaLoaiHang());
        return "admin/quan-ly-loai-hang";
    }
    
    @PostMapping("/loai-hang/them")
    public String themLoaiHang(@RequestParam String tenLoai,
                              @RequestParam(required = false) String moTa,
                              HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        LoaiHang loaiHang = new LoaiHang();
        loaiHang.setTenLoai(tenLoai);
        loaiHang.setMoTa(moTa);
        loaiHangService.themLoaiHang(loaiHang);
        return "redirect:/admin/loai-hang";
    }
    
    @PostMapping("/loai-hang/cap-nhat")
    public String capNhatLoaiHang(@RequestParam Integer id,
                                  @RequestParam String tenLoai,
                                  @RequestParam(required = false) String moTa,
                                  HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        LoaiHang loaiHang = loaiHangService.layLoaiHangTheoId(id);
        if (loaiHang != null) {
            loaiHang.setTenLoai(tenLoai);
            loaiHang.setMoTa(moTa);
            loaiHangService.capNhatLoaiHang(loaiHang);
        }
        return "redirect:/admin/loai-hang";
    }
    
    @PostMapping("/loai-hang/xoa")
    public String xoaLoaiHang(@RequestParam Integer id, HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        loaiHangService.xoaLoaiHang(id);
        return "redirect:/admin/loai-hang";
    }
    
    // Quản lý nhà sản xuất
    @GetMapping("/nha-san-xuat")
    public String quanLyNhaSanXuat(HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        model.addAttribute("danhSachNhaSanXuat", nhaSanXuatService.layTatCaNhaSanXuat());
        return "admin/quan-ly-nha-san-xuat";
    }
    
    @PostMapping("/nha-san-xuat/them")
    public String themNhaSanXuat(@RequestParam String tenNhaSanXuat,
                                @RequestParam(required = false) String diaChi,
                                @RequestParam(required = false) String soDienThoai,
                                HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        NhaSanXuat nhaSanXuat = new NhaSanXuat();
        nhaSanXuat.setTenNhaSanXuat(tenNhaSanXuat);
        nhaSanXuat.setDiaChi(diaChi);
        nhaSanXuat.setSoDienThoai(soDienThoai);
        nhaSanXuatService.themNhaSanXuat(nhaSanXuat);
        return "redirect:/admin/nha-san-xuat";
    }
    
    @PostMapping("/nha-san-xuat/cap-nhat")
    public String capNhatNhaSanXuat(@RequestParam Integer id,
                                    @RequestParam String tenNhaSanXuat,
                                    @RequestParam(required = false) String diaChi,
                                    @RequestParam(required = false) String soDienThoai,
                                    HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        NhaSanXuat nhaSanXuat = nhaSanXuatService.layNhaSanXuatTheoId(id);
        if (nhaSanXuat != null) {
            nhaSanXuat.setTenNhaSanXuat(tenNhaSanXuat);
            nhaSanXuat.setDiaChi(diaChi);
            nhaSanXuat.setSoDienThoai(soDienThoai);
            nhaSanXuatService.capNhatNhaSanXuat(nhaSanXuat);
        }
        return "redirect:/admin/nha-san-xuat";
    }
    
    @PostMapping("/nha-san-xuat/xoa")
    public String xoaNhaSanXuat(@RequestParam Integer id, HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        nhaSanXuatService.xoaNhaSanXuat(id);
        return "redirect:/admin/nha-san-xuat";
    }
    
    // Quản lý đơn hàng
    @GetMapping("/don-hang")
    public String quanLyDonHang(HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        model.addAttribute("danhSachDonHang", donHangService.layTatCaDonHang());
        return "admin/quan-ly-don-hang";
    }
    
    @GetMapping("/don-hang/{id}")
    public String chiTietDonHang(@PathVariable Integer id, HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        var donHang = donHangService.layDonHangTheoId(id);
        model.addAttribute("donHang", donHang);
        return "admin/chi-tiet-don-hang";
    }
    
    @PostMapping("/don-hang/cap-nhat-trang-thai")
    public String capNhatTrangThaiDonHang(@RequestParam Integer id,
                                          @RequestParam String trangThai,
                                          HttpSession session) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        donHangService.capNhatTrangThaiDonHang(id, trangThai);
        return "redirect:/admin/don-hang/" + id;
    }
    
    // Thống kê
    @GetMapping("/thong-ke")
    public String thongKe(HttpSession session, Model model) {
        if (!kiemTraAdmin(session)) {
            return redirectDangNhap();
        }
        
        Map<String, Object> thongKe = thongKeService.layThongKeTongQuan();
        List<Object[]> sanPhamBanChay = thongKeService.laySanPhamBanChay(10);
        List<SanPham> sanPhamTonKhoThap = thongKeService.laySanPhamTonKhoThap(10);
        
        model.addAttribute("thongKe", thongKe);
        model.addAttribute("sanPhamBanChay", sanPhamBanChay);
        model.addAttribute("sanPhamTonKhoThap", sanPhamTonKhoThap);
        return "admin/thong-ke";
    }
}

