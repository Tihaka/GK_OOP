package mypack;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DangKy {
    private String maDK; // PK
    // FK
    private String maHV;
    private String maLop;
    private LocalDate ngayDK;
    private double hocPhiChot;
    private Double diem; // cho phep null

    private HocVien hocVien;
    private LopHoc lopHoc;
    private List<PhieuThu> dsPhieuThu;

    public DangKy(String maDK, String maHV, String maLop, LocalDate ngayDK, double hocPhiChot, Double diem) {
        this.maDK = maDK;
        this.maHV = maHV;
        this.maLop = maLop;
        this.ngayDK = ngayDK;
        this.hocPhiChot = hocPhiChot;
        this.diem = diem;
        this.dsPhieuThu = new ArrayList<>();
    }

    public String getMaDK() {
        return maDK;
    }

    public void setMaDK(String maDK) {
        this.maDK = maDK;
    }

    public String getMaHV() {
        return maHV;
    }

    public void setMaHV(String maHV) {
        this.maHV = maHV;
    }

    public String getMaLop() {
        return maLop;
    }

    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }

    public LocalDate getNgayDK() {
        return ngayDK;
    }

    public void setNgayDK(LocalDate ngayDK) {
        this.ngayDK = ngayDK;
    }

    public double getHocPhiChot() {
        return hocPhiChot;
    }

    public void setHocPhiChot(double hocPhiChot) {
        this.hocPhiChot = hocPhiChot;
    }

    public Double getDiem() {
        return diem;
    }

    public void setDiem(Double diem) {
        this.diem = diem;
    }

    public HocVien getHocVien() {
        return hocVien;
    }

    public void setHocVien(HocVien hocVien) {
        this.hocVien = hocVien;
    }

    public LopHoc getLopHoc() {
        return lopHoc;
    }

    public void setLopHoc(LopHoc lopHoc) {
        this.lopHoc = lopHoc;
    }

    public List<PhieuThu> getDsPhieuThu() {
        return dsPhieuThu;
    }

    public void setDsPhieuThu(List<PhieuThu> dsPhieuThu) {
        this.dsPhieuThu = dsPhieuThu;
    }
}
