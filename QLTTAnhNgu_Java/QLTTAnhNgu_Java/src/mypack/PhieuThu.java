package mypack;

import java.time.LocalDate;

public class PhieuThu {
    private String soPhieu; // PK
    // FK
    private String maDK;
    private String maNV;
    private LocalDate ngayThu;
    private double soTien;

    private DangKy dangKy;
    private NhanVien nhanVien;

    public PhieuThu(String soPhieu, String maDK, String maNV, LocalDate ngayThu, double soTien) {
        this.soPhieu = soPhieu;
        this.maDK = maDK;
        this.maNV = maNV;
        this.ngayThu = ngayThu;
        this.soTien = soTien;
    }

    public String getSoPhieu() {
        return soPhieu;
    }

    public void setSoPhieu(String soPhieu) {
        this.soPhieu = soPhieu;
    }

    public String getMaDK() {
        return maDK;
    }

    public void setMaDK(String maDK) {
        this.maDK = maDK;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public LocalDate getNgayThu() {
        return ngayThu;
    }

    public void setNgayThu(LocalDate ngayThu) {
        this.ngayThu = ngayThu;
    }

    public double getSoTien() {
        return soTien;
    }

    public void setSoTien(double soTien) {
        this.soTien = soTien;
    }

    public DangKy getDangKy() {
        return dangKy;
    }

    public void setDangKy(DangKy dangKy) {
        this.dangKy = dangKy;
    }

    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }
}
