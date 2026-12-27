package mypack;

import java.util.ArrayList;
import java.util.List;

public class ChuongTrinh {
    private String maCT; // PK
    private String tenCT;
    private List<KhoaHoc> dsKhoaHoc;

    public ChuongTrinh(String maCT, String tenCT) {
        this.maCT = maCT;
        this.tenCT = tenCT;
        this.dsKhoaHoc = new ArrayList<>();
    }

    public String getMaCT() {
        return maCT;
    }

    public void setMaCT(String maCT) {
        this.maCT = maCT;
    }

    public String getTenCT() {
        return tenCT;
    }

    public void setTenCT(String tenCT) {
        this.tenCT = tenCT;
    }

    public List<KhoaHoc> getDsKhoaHoc() {
        return dsKhoaHoc;
    }

    public void setDsKhoaHoc(List<KhoaHoc> dsKhoaHoc) {
        this.dsKhoaHoc = dsKhoaHoc;
    }
}
