package mypack;

import java.util.ArrayList;
import java.util.List;

public class PhongHoc {
    private String maPhong; // PK
    private String tenPhong;
    private int sucChua;
    private List<LopHoc> dsLopHoc;

    public PhongHoc(String maPhong, String tenPhong, int sucChua) {
        this.maPhong = maPhong;
        this.tenPhong = tenPhong;
        this.sucChua = sucChua;
        this.dsLopHoc = new ArrayList<>();
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public String getTenPhong() {
        return tenPhong;
    }

    public void setTenPhong(String tenPhong) {
        this.tenPhong = tenPhong;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }

    public List<LopHoc> getDsLopHoc() {
        return dsLopHoc;
    }

    public void setDsLopHoc(List<LopHoc> dsLopHoc) {
        this.dsLopHoc = dsLopHoc;
    }
}
