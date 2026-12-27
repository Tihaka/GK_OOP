package mypack;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LopHoc {
    private String maLop; // PK
    private String tenLop;
    // FK
    private String maKH;
    private String maGV;
    private String maPhong;
    private LocalDate ngayKhaiGiang;

    private KhoaHoc khoaHoc;
    private GiaoVien giaoVien;
    private PhongHoc phongHoc;
    private List<DangKy> dsDangKy;

    public LopHoc(String maLop, String tenLop, String maKH, String maGV, String maPhong, LocalDate ngayKhaiGiang) {
        this.maLop = maLop;
        this.tenLop = tenLop;
        this.maKH = maKH;
        this.maGV = maGV;
        this.maPhong = maPhong;
        this.ngayKhaiGiang = ngayKhaiGiang;
        this.dsDangKy = new ArrayList<>();
    }

    public String getMaLop() {
        return maLop;
    }

    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }

    public String getTenLop() {
        return tenLop;
    }

    public void setTenLop(String tenLop) {
        this.tenLop = tenLop;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public LocalDate getNgayKhaiGiang() {
        return ngayKhaiGiang;
    }

    public void setNgayKhaiGiang(LocalDate ngayKhaiGiang) {
        this.ngayKhaiGiang = ngayKhaiGiang;
    }

    public KhoaHoc getKhoaHoc() {
        return khoaHoc;
    }

    public void setKhoaHoc(KhoaHoc khoaHoc) {
        this.khoaHoc = khoaHoc;
    }

    public GiaoVien getGiaoVien() {
        return giaoVien;
    }

    public void setGiaoVien(GiaoVien giaoVien) {
        this.giaoVien = giaoVien;
    }

    public PhongHoc getPhongHoc() {
        return phongHoc;
    }

    public void setPhongHoc(PhongHoc phongHoc) {
        this.phongHoc = phongHoc;
    }

    public List<DangKy> getDsDangKy() {
        return dsDangKy;
    }

    public void setDsDangKy(List<DangKy> dsDangKy) {
        this.dsDangKy = dsDangKy;
    }
}
