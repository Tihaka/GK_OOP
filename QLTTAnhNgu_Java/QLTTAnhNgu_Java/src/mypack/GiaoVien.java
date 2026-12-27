package mypack;

import java.util.ArrayList;
import java.util.List;

public class GiaoVien {
    private String maGV; // PK
    private String hoTen;
    private List<LopHoc> dsLopHoc;

    public GiaoVien(String maGV, String hoTen) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.dsLopHoc = new ArrayList<>();
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public List<LopHoc> getDsLopHoc() {
        return dsLopHoc;
    }

    public void setDsLopHoc(List<LopHoc> dsLopHoc) {
        this.dsLopHoc = dsLopHoc;
    }
}
