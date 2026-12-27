package mypack;

import java.util.ArrayList;
import java.util.List;

public class KhoaHoc {
    private String maKH; // PK
    private String tenKH;
    // FK
    private String maCT;
    private ChuongTrinh chuongTrinh;
    private List<LopHoc> dsLopHoc;

    public KhoaHoc(String maKH, String tenKH, String maCT) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.maCT = maCT;
        this.dsLopHoc = new ArrayList<>();
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public String getMaCT() {
        return maCT;
    }

    public void setMaCT(String maCT) {
        this.maCT = maCT;
    }

    public ChuongTrinh getChuongTrinh() {
        return chuongTrinh;
    }

    public void setChuongTrinh(ChuongTrinh chuongTrinh) {
        this.chuongTrinh = chuongTrinh;
    }

    public List<LopHoc> getDsLopHoc() {
        return dsLopHoc;
    }

    public void setDsLopHoc(List<LopHoc> dsLopHoc) {
        this.dsLopHoc = dsLopHoc;
    }
}
