package mypack;

import java.util.ArrayList;
import java.util.List;

public class NhanVien {
    private String maNV; // PK
    private String hoTen;
    private List<PhieuThu> dsPhieuThu;

    public NhanVien(String maNV, String hoTen) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.dsPhieuThu = new ArrayList<>();
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public List<PhieuThu> getDsPhieuThu() {
        return dsPhieuThu;
    }

    public void setDsPhieuThu(List<PhieuThu> dsPhieuThu) {
        this.dsPhieuThu = dsPhieuThu;
    }
}
