package mypack;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class QLTTAnhNgu {
    static List<ChuongTrinh> dsChuongTrinh = new ArrayList<>();
    static List<KhoaHoc> dsKhoaHoc = new ArrayList<>();
    static List<GiaoVien> dsGiaoVien = new ArrayList<>();
    static List<PhongHoc> dsPhongHoc = new ArrayList<>();
    static List<LopHoc> dsLopHoc = new ArrayList<>();
    static List<HocVien> dsHocVien = new ArrayList<>();
    static List<DangKy> dsDangKy = new ArrayList<>();
    static List<NhanVien> dsNhanVien = new ArrayList<>();
    static List<PhieuThu> dsPhieuThu = new ArrayList<>();

    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        public static void TaoDuLieu() {
        // Xoa du lieu cu neu goi lai TaoDuLieu() nhieu lan
        dsChuongTrinh.clear();
        dsKhoaHoc.clear();
        dsGiaoVien.clear();
        dsPhongHoc.clear();
        dsLopHoc.clear();
        dsHocVien.clear();
        dsDangKy.clear();
        dsNhanVien.clear();
        dsPhieuThu.clear();

        // 1. ChuongTrinh (3)
        dsChuongTrinh.add(new ChuongTrinh("CT01", "Tieng Anh Giao Tiep"));
        dsChuongTrinh.add(new ChuongTrinh("CT02", "Luyen Thi Chung Chi Quoc Te"));
        dsChuongTrinh.add(new ChuongTrinh("CT03", "Tieng Anh Doanh Nghiep"));

        // 2. KhoaHoc (6)
        dsKhoaHoc.add(new KhoaHoc("KH01", "Giao Tiep Co Ban", "CT01"));
        dsKhoaHoc.add(new KhoaHoc("KH02", "IELTS Foundation", "CT02"));
        dsKhoaHoc.add(new KhoaHoc("KH03", "TOEIC 650+", "CT02"));
        dsKhoaHoc.add(new KhoaHoc("KH04", "IELTS Intensive (Chua mo lop)", "CT02")); // Cau 05
        dsKhoaHoc.add(new KhoaHoc("KH05", "Giao Tiep Phan Xa", "CT01"));
        dsKhoaHoc.add(new KhoaHoc("KH06", "Business English (Chua mo lop)", "CT03")); // Cau 05

        // 3. GiaoVien (4)
        dsGiaoVien.add(new GiaoVien("GV01", "Nguyen Van An"));
        dsGiaoVien.add(new GiaoVien("GV02", "Tran Thi Binh"));
        dsGiaoVien.add(new GiaoVien("GV03", "Le Hoang Cuong")); // Chua co lop - Cau 08
        dsGiaoVien.add(new GiaoVien("GV04", "Pham Ngoc Diem"));

        // 4. PhongHoc (3)
        dsPhongHoc.add(new PhongHoc("P01", "Phong A101", 2));  // Cau 07 (lop day 2/2)
        dsPhongHoc.add(new PhongHoc("P02", "Phong A102", 20));
        dsPhongHoc.add(new PhongHoc("P03", "Phong B201", 3));  // Test lop day 3/3

        // 5. LopHoc (6)
        dsLopHoc.add(new LopHoc("L01", "IELTS F1 - Sang", "KH02", "GV01", "P01", LocalDate.of(2026, 10, 5)));
        dsLopHoc.add(new LopHoc("L02", "TOEIC 650 - Toi", "KH03", "GV01", "P02", LocalDate.of(2026, 10, 15)));
        dsLopHoc.add(new LopHoc("L03", "Giao Tiep 01", "KH01", "GV02", "P02", LocalDate.of(2026, 11, 1))); // Chua co diem
        dsLopHoc.add(new LopHoc("L04", "IELTS F2 - Chieu", "KH02", "GV02", "P02", LocalDate.of(2026, 10, 25))); // Si so 0
        dsLopHoc.add(new LopHoc("L05", "Phan Xa K01", "KH05", "GV04", "P03", LocalDate.of(2026, 10, 10))); // Lop day 3/3
        dsLopHoc.add(new LopHoc("L06", "Giao Tiep 02", "KH01", "GV04", "P02", LocalDate.of(2026, 9, 28))); // Thang 9

        // 6. HocVien (8 - da doi ten)
        dsHocVien.add(new HocVien("HV01", "Tran Minh Khang"));
        dsHocVien.add(new HocVien("HV02", "Nguyen Thao Vy"));
        dsHocVien.add(new HocVien("HV03", "Le Duc Anh"));
        dsHocVien.add(new HocVien("HV04", "Pham Gia Han"));     // Chua ghi danh - Cau 10
        dsHocVien.add(new HocVien("HV05", "Hoang Tuan Kiet"));
        dsHocVien.add(new HocVien("HV06", "Bui Phuong Linh"));
        dsHocVien.add(new HocVien("HV07", "Do Quoc Huy"));
        dsHocVien.add(new HocVien("HV08", "Ngo Bao Tram"));     // Chua ghi danh - Cau 10

        // 7. DangKy (10)
        dsDangKy.add(new DangKy("DK01", "HV01", "L01", LocalDate.of(2026, 9, 20), 5000000, 8.5));
        dsDangKy.add(new DangKy("DK02", "HV02", "L01", LocalDate.of(2026, 9, 22), 5000000, 8.5)); // Dong hang 8.5, L01 day 2/2
        dsDangKy.add(new DangKy("DK03", "HV01", "L02", LocalDate.of(2026, 9, 25), 4500000, 7.5)); // HV01 hoc 2 lop
        dsDangKy.add(new DangKy("DK10", "HV03", "L02", LocalDate.of(2026, 9, 28), 4500000, 9.0)); // Cau 04
        dsDangKy.add(new DangKy("DK11", "HV02", "L03", LocalDate.of(2026, 10, 20), 3000000, null)); // Chua co diem, chua co phieu
        dsDangKy.add(new DangKy("DK12", "HV05", "L05", LocalDate.of(2026, 9, 18), 3500000, 8.0));
        dsDangKy.add(new DangKy("DK13", "HV06", "L05", LocalDate.of(2026, 9, 19), 3500000, 9.2)); // Dung dau L05
        dsDangKy.add(new DangKy("DK14", "HV07", "L05", LocalDate.of(2026, 9, 21), 3500000, 9.2)); // Dong hang L05 (3/3 day)
        dsDangKy.add(new DangKy("DK15", "HV05", "L06", LocalDate.of(2026, 9, 10), 3000000, 7.8)); // HV05 hoc 2 lop
        dsDangKy.add(new DangKy("DK16", "HV06", "L02", LocalDate.of(2026, 9, 27), 4500000, 8.2)); // HV06 hoc 2 lop

        // 8. NhanVien (3)
        dsNhanVien.add(new NhanVien("NV01", "Hoang Thu Trang"));
        dsNhanVien.add(new NhanVien("NV02", "Bui Van Nam"));
        dsNhanVien.add(new NhanVien("NV03", "Vo Minh Chau"));

        // 9. PhieuThu (10)
        dsPhieuThu.add(new PhieuThu("PT01", "DK01", "NV01", LocalDate.of(2026, 9, 20), 3000000));
        dsPhieuThu.add(new PhieuThu("PT02", "DK01", "NV02", LocalDate.of(2026, 10, 1), 2000000));  // Du 5tr (2 lan)
        dsPhieuThu.add(new PhieuThu("PT03", "DK02", "NV01", LocalDate.of(2026, 9, 22), 2000000));  // Con no 3tr
        dsPhieuThu.add(new PhieuThu("PT04", "DK10", "NV01", LocalDate.of(2026, 9, 28), 2500000));
        dsPhieuThu.add(new PhieuThu("PT05", "DK10", "NV02", LocalDate.of(2026, 10, 5), 2000000));  // Du 4.5tr (2 lan)
        dsPhieuThu.add(new PhieuThu("PT06", "DK12", "NV03", LocalDate.of(2026, 9, 18), 1500000));
        dsPhieuThu.add(new PhieuThu("PT07", "DK12", "NV01", LocalDate.of(2026, 10, 12), 2000000)); // Du 3.5tr (2 lan)
        dsPhieuThu.add(new PhieuThu("PT08", "DK13", "NV02", LocalDate.of(2026, 9, 19), 3500000));  // Du 1 lan
        dsPhieuThu.add(new PhieuThu("PT09", "DK14", "NV03", LocalDate.of(2026, 9, 21), 1000000));  // Con no 2.5tr
        dsPhieuThu.add(new PhieuThu("PT10", "DK15", "NV01", LocalDate.of(2026, 11, 2), 3000000));  // Phat sinh thang 11

        // Index theo khoa chinh de gan lien ket O(1)
        Map<String, ChuongTrinh> mapCT = dsChuongTrinh.stream()
                .collect(Collectors.toMap(ChuongTrinh::getMaCT, x -> x));
        Map<String, KhoaHoc> mapKH = dsKhoaHoc.stream()
                .collect(Collectors.toMap(KhoaHoc::getMaKH, x -> x));
        Map<String, GiaoVien> mapGV = dsGiaoVien.stream()
                .collect(Collectors.toMap(GiaoVien::getMaGV, x -> x));
        Map<String, PhongHoc> mapPhong = dsPhongHoc.stream()
                .collect(Collectors.toMap(PhongHoc::getMaPhong, x -> x));
        Map<String, HocVien> mapHV = dsHocVien.stream()
                .collect(Collectors.toMap(HocVien::getMaHV, x -> x));
        Map<String, LopHoc> mapLop = dsLopHoc.stream()
                .collect(Collectors.toMap(LopHoc::getMaLop, x -> x));
        Map<String, DangKy> mapDK = dsDangKy.stream()
                .collect(Collectors.toMap(DangKy::getMaDK, x -> x));
        Map<String, NhanVien> mapNV = dsNhanVien.stream()
                .collect(Collectors.toMap(NhanVien::getMaNV, x -> x));

        for (KhoaHoc kh : dsKhoaHoc) {
            ChuongTrinh ct = mapCT.get(kh.getMaCT());
            kh.setChuongTrinh(ct);
            if (ct != null) ct.getDsKhoaHoc().add(kh);
        }

        for (LopHoc lh : dsLopHoc) {
            KhoaHoc kh = mapKH.get(lh.getMaKH());
            GiaoVien gv = mapGV.get(lh.getMaGV());
            PhongHoc p = mapPhong.get(lh.getMaPhong());

            lh.setKhoaHoc(kh);
            lh.setGiaoVien(gv);
            lh.setPhongHoc(p);

            if (kh != null) kh.getDsLopHoc().add(lh);
            if (gv != null) gv.getDsLopHoc().add(lh);
            if (p != null) p.getDsLopHoc().add(lh);
        }

        for (DangKy dk : dsDangKy) {
            HocVien hv = mapHV.get(dk.getMaHV());
            LopHoc lh = mapLop.get(dk.getMaLop());

            dk.setHocVien(hv);
            dk.setLopHoc(lh);

            if (hv != null) hv.getDsDangKy().add(dk);
            if (lh != null) lh.getDsDangKy().add(dk);
        }

        for (PhieuThu pt : dsPhieuThu) {
            DangKy dk = mapDK.get(pt.getMaDK());
            NhanVien nv = mapNV.get(pt.getMaNV());

            pt.setDangKy(dk);
            pt.setNhanVien(nv);

            if (dk != null) dk.getDsPhieuThu().add(pt);
            if (nv != null) nv.getDsPhieuThu().add(pt);
        }
    }

    // Cau 01. Lop khai giang thang 10
    public static void Cau01() {
        LocalDate tuNgay = LocalDate.of(2026, 10, 1);
        LocalDate denNgay = LocalDate.of(2026, 10, 31);

        List<LopHoc> kq = dsLopHoc.stream()
                .filter(lh -> !lh.getNgayKhaiGiang().isBefore(tuNgay) && !lh.getNgayKhaiGiang().isAfter(denNgay))
                .sorted(Comparator.comparing(LopHoc::getNgayKhaiGiang).thenComparing(LopHoc::getMaLop))
                .collect(Collectors.toList());

        System.out.println("=== CAU 01: LOP KHAI GIANG THANG 10/2026 ===");
        for (LopHoc x : kq) {
            System.out.printf("%-8s | %-25s | %s%n", x.getMaLop(), x.getTenLop(), x.getNgayKhaiGiang().format(fmt));
        }
    }

    // Cau 02. Lop thuoc chuong trinh luyen thi (CT02)
    public static void Cau02() {
        List<LopHoc> kq = dsLopHoc.stream()
                .filter(lh -> lh.getKhoaHoc().getMaCT().equals("CT02"))
                .sorted(Comparator.comparing(LopHoc::getMaLop))
                .collect(Collectors.toList());

        System.out.println("=== CAU 02: LOP THUOC CHUONG TRINH LUYEN THI (CT02) ===");
        for (LopHoc x : kq) {
            System.out.printf("%-8s | %-20s | %-28s | %s%n",
                    x.getMaLop(),
                    x.getKhoaHoc().getTenKH(),
                    x.getKhoaHoc().getChuongTrinh().getTenCT(),
                    x.getGiaoVien().getHoTen());
        }
    }

    // Cau 03. Danh sach lop cua mot hoc vien (HV01)
    public static void Cau03() {
        List<DangKy> kq = dsDangKy.stream()
                .filter(dk -> dk.getMaHV().equals("HV01"))
                .sorted(Comparator.comparing(DangKy::getNgayDK))
                .collect(Collectors.toList());

        System.out.println("=== CAU 03: DANH SACH LOP CUA HOC VIEN HV01 ===");
        for (DangKy x : kq) {
            System.out.printf("%-8s | %-22s | %s | %,.0f VND%n",
                    x.getMaLop(),
                    x.getLopHoc().getTenLop(),
                    x.getNgayDK().format(fmt),
                    x.getHocPhiChot());
        }
    }

    // Cau 04. So thu cua mot dang ky (DK10)
    public static void Cau04() {
        List<PhieuThu> kq = dsPhieuThu.stream()
                .filter(pt -> pt.getMaDK().equals("DK10"))
                .sorted(Comparator.comparing(PhieuThu::getNgayThu).thenComparing(PhieuThu::getSoPhieu))
                .collect(Collectors.toList());

        System.out.println("=== CAU 04: SO THU CUA DANG KY DK10 ===");
        for (PhieuThu x : kq) {
            System.out.printf("%-8s | %s | %,11.0f VND | %s%n",
                    x.getSoPhieu(),
                    x.getNgayThu().format(fmt),
                    x.getSoTien(),
                    x.getNhanVien().getHoTen());
        }
    }

    // Cau 05. Khoa hoc chua mo lop
    public static void Cau05() {
        List<KhoaHoc> kq = dsKhoaHoc.stream()
                .filter(kh -> kh.getDsLopHoc().isEmpty())
                .collect(Collectors.toList());

        System.out.println("=== CAU 05: KHOA HOC CHUA MO LOP ===");
        for (KhoaHoc x : kq) {
            System.out.printf("%-8s | %-30s | %s%n",
                    x.getMaKH(),
                    x.getTenKH(),
                    x.getChuongTrinh().getTenCT());
        }
    }

    // Cau 06. Si so va so cho con lai
    public static void Cau06() {
        List<LopHoc> kq = dsLopHoc.stream()
                .sorted(Comparator.comparing(LopHoc::getMaLop))
                .collect(Collectors.toList());

        System.out.println("=== CAU 06: SI SO VA SO CHO CON LAI ===");
        for (LopHoc lh : kq) {
            int sucChua = lh.getPhongHoc().getSucChua();
            int siSo = lh.getDsDangKy().size();
            int conLai = sucChua - siSo;
            System.out.printf("%-8s | Suc chua: %3d | Si so: %3d | Con lai: %3d%n",
                    lh.getMaLop(), sucChua, siSo, conLai);
        }
    }

    // Cau 07. Phat hien lop da day
    public static void Cau07() {
        List<LopHoc> kq = dsLopHoc.stream()
                .filter(lh -> lh.getDsDangKy().size() >= lh.getPhongHoc().getSucChua())
                .collect(Collectors.toList());

        System.out.println("=== CAU 07: PHAT HIEN LOP DA DAY ===");
        for (LopHoc lh : kq) {
            System.out.printf("%-8s | %-15s | Si so: %d/%d%n",
                    lh.getMaLop(),
                    lh.getPhongHoc().getTenPhong(),
                    lh.getDsDangKy().size(),
                    lh.getPhongHoc().getSucChua());
        }
    }

    // Cau 08. Khoi luong giang day
    public static void Cau08() {
        System.out.println("=== CAU 08: KHOI LUONG GIANG DAY ===");
        for (GiaoVien gv : dsGiaoVien) {
            int soLop = gv.getDsLopHoc().size();
            long soKhoaKhacNhau = gv.getDsLopHoc().stream()
                    .map(LopHoc::getMaKH)
                    .distinct()
                    .count();
            System.out.printf("%-8s | %-20s | So lop: %2d | So khoa khac nhau: %2d%n",
                    gv.getMaGV(), gv.getHoTen(), soLop, soKhoaKhacNhau);
        }
    }

    // Cau 09. Hoc vien hoc nhieu lop
    public static void Cau09() {
        List<HocVien> kq = dsHocVien.stream()
                .filter(hv -> hv.getDsDangKy().stream().map(DangKy::getMaLop).distinct().count() >= 2)
                .sorted(Comparator
                        .comparingLong((HocVien hv) -> hv.getDsDangKy().stream().map(DangKy::getMaLop).distinct().count())
                        .reversed()
                        .thenComparing(HocVien::getMaHV))
                .collect(Collectors.toList());

        System.out.println("=== CAU 09: HOC VIEN HOC NHIEU LOP (>= 2 LOP) ===");
        for (HocVien hv : kq) {
            long soLop = hv.getDsDangKy().stream().map(DangKy::getMaLop).distinct().count();
            System.out.printf("%-8s | %-20s | So lop: %d%n", hv.getMaHV(), hv.getHoTen(), soLop);
        }
    }

    // Cau 10. Hoc vien chua ghi danh
    public static void Cau10() {
        List<HocVien> kq = dsHocVien.stream()
                .filter(hv -> hv.getDsDangKy().isEmpty())
                .collect(Collectors.toList());

        System.out.println("=== CAU 10: HOC VIEN CHUA GHI DANH ===");
        for (HocVien hv : kq) {
            System.out.printf("%-8s | %s%n", hv.getMaHV(), hv.getHoTen());
        }
    }

    // Cau 11. Cong no theo dang ky
    public static void Cau11() {
        List<DangKy> kq = dsDangKy.stream()
                .filter(dk -> {
                    double daThu = dk.getDsPhieuThu().stream().mapToDouble(PhieuThu::getSoTien).sum();
                    return (dk.getHocPhiChot() - daThu) > 0;
                })
                .sorted(Comparator.comparingDouble((DangKy dk) -> {
                    double daThu = dk.getDsPhieuThu().stream().mapToDouble(PhieuThu::getSoTien).sum();
                    return dk.getHocPhiChot() - daThu;
                }).reversed())
                .collect(Collectors.toList());

        System.out.println("=== CAU 11: CONG NO THEO DANG KY ===");
        for (DangKy dk : kq) {
            double daThu = dk.getDsPhieuThu().stream().mapToDouble(PhieuThu::getSoTien).sum();
            double conNo = dk.getHocPhiChot() - daThu;
            System.out.printf("%-8s | Hoc phi: %,10.0f | Da thu: %,10.0f | Con no: %,10.0f%n",
                    dk.getMaDK(), dk.getHocPhiChot(), daThu, conNo);
        }
    }

    // Cau 12. Thanh toan du qua nhieu lan
    public static void Cau12() {
        List<DangKy> kq = dsDangKy.stream()
                .filter(dk -> dk.getDsPhieuThu().size() >= 2
                        && dk.getDsPhieuThu().stream().mapToDouble(PhieuThu::getSoTien).sum() == dk.getHocPhiChot())
                .collect(Collectors.toList());

        System.out.println("=== CAU 12: THANH TOAN DU QUA NHIEU LAN ===");
        for (DangKy dk : kq) {
            double tongThu = dk.getDsPhieuThu().stream().mapToDouble(PhieuThu::getSoTien).sum();
            System.out.printf("%-8s | %-20s | So phieu: %d | Tong thu: %,.0f%n",
                    dk.getMaDK(), dk.getHocVien().getHoTen(), dk.getDsPhieuThu().size(), tongThu);
        }
    }

    // Cau 13. Bao cao thuc thu hang thang
    public static void Cau13() {
        Map<YearMonth, List<PhieuThu>> nhomThang = dsPhieuThu.stream()
                .collect(Collectors.groupingBy(
                        pt -> YearMonth.from(pt.getNgayThu()),
                        TreeMap::new,
                        Collectors.toList()
                ));

        System.out.println("=== CAU 13: BAO CAO THUC THU HANG THANG ===");
        for (Map.Entry<YearMonth, List<PhieuThu>> entry : nhomThang.entrySet()) {
            YearMonth ym = entry.getKey();
            List<PhieuThu> list = entry.getValue();
            double tongThu = list.stream().mapToDouble(PhieuThu::getSoTien).sum();
            System.out.printf("Thang %02d/%d | So phieu: %2d | Tong thuc thu: %,11.0f VND%n",
                    ym.getMonthValue(), ym.getYear(), list.size(), tongThu);
        }
    }

    // Cau 14. Diem trung binh cua lop
    public static void Cau14() {
        System.out.println("=== CAU 14: DIEM TRUNG BINH CUA LOP ===");
        for (LopHoc lh : dsLopHoc) {
            List<DangKy> coDiem = lh.getDsDangKy().stream()
                    .filter(dk -> dk.getDiem() != null)
                    .collect(Collectors.toList());

            OptionalDouble avg = coDiem.stream().mapToDouble(DangKy::getDiem).average();
            String dtb = avg.isPresent() ? String.format("%.2f", avg.getAsDouble()) : "NULL";
            System.out.printf("%-8s | So HV co diem: %2d | Diem TB: %s%n",
                    lh.getMaLop(), coDiem.size(), dtb);
        }
    }

    // Cau 15. Tuyen duong hoc vien dung dau tung lop
    public static void Cau15() {
        System.out.println("=== CAU 15: TUYEN DUONG HOC VIEN DUNG DAU TUNG LOP ===");
        for (LopHoc lh : dsLopHoc) {
            OptionalDouble maxOpt = lh.getDsDangKy().stream()
                    .filter(dk -> dk.getDiem() != null)
                    .mapToDouble(DangKy::getDiem)
                    .max();

            if (maxOpt.isPresent()) {
                double diemCaoNhat = maxOpt.getAsDouble();
                List<DangKy> dungDau = lh.getDsDangKy().stream()
                        .filter(dk -> dk.getDiem() != null && dk.getDiem() == diemCaoNhat)
                        .collect(Collectors.toList());

                for (DangKy dk : dungDau) {
                    System.out.printf("%-8s | %-8s | %-20s | Diem: %.2f%n",
                            lh.getMaLop(), dk.getMaHV(), dk.getHocVien().getHoTen(), dk.getDiem());
                }
            }
        }
    }

    public static void main(String[] args) {
        TaoDuLieu();

        Cau01(); System.out.println();
        Cau02(); System.out.println();
        Cau03(); System.out.println();
        Cau04(); System.out.println();
        Cau05(); System.out.println();
        Cau06(); System.out.println();
        Cau07(); System.out.println();
        Cau08(); System.out.println();
        Cau09(); System.out.println();
        Cau10(); System.out.println();
        Cau11(); System.out.println();
        Cau12(); System.out.println();
        Cau13(); System.out.println();
        Cau14(); System.out.println();
        Cau15();
    }
}
