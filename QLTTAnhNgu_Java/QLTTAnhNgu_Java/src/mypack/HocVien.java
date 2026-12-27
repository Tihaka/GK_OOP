package mypack;

import java.util.ArrayList;
import java.util.List;

public class HocVien {
    private String maHV; // PK
    private String hoTen;
    private List<DangKy> dsDangKy;

    public HocVien(String maHV, String hoTen) {
        this.maHV = maHV;
        this.hoTen = hoTen;
        this.dsDangKy = new ArrayList<>();
    }

    public String getMaHV() {
        return maHV;
    }

    public void setMaHV(String maHV) {
        this.maHV = maHV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public List<DangKy> getDsDangKy() {
        return dsDangKy;
    }

    public void setDsDangKy(List<DangKy> dsDangKy) {
        this.dsDangKy = dsDangKy;
    }
}
