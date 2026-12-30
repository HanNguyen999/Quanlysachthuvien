package quanlisachthuvien;

import java.io.*;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    public void themSach(Sach s) {
        if (timTheoMa(s.getMaSach()) != null) {
            throw new IllegalArgumentException("Mã sách '" + s.getMaSach() + "' đã tồn tại!");
        }
        danhSach.add(s);
    }

    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println(">> Danh sách sách hiện đang trống.");
            return;
        }
        for (Sach s : danhSach) {
            s.hienThiThongTin();
        }
    }

    public Sach timTheoMa(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        return null;
    }

    public void xoaTheoMa(String maSach) {
        Sach s = timTheoMa(maSach);
        if (s == null) {
            throw new NoSuchElementException("Không tìm thấy sách có mã: " + maSach);
        }
        danhSach.remove(s);
    }

    public void capNhatTheoMa(String maSach, Scanner sc) {
        Sach s = timTheoMa(maSach);
        if (s == null) {
            throw new NoSuchElementException("Không tìm thấy sách có mã: " + maSach);
        }
        System.out.print("Tên sách mới: "); s.setTenSach(sc.nextLine().trim());
        System.out.print("Nhà xuất bản mới: "); s.setNhaXuatBan(sc.nextLine().trim());
        System.out.print("Ngày nhập mới (dd/MM/yyyy): "); s.setNgayNhap(sc.nextLine().trim());
        System.out.print("Đơn giá mới: "); s.setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Số lượng mới: "); s.setSoLuong(Integer.parseInt(sc.nextLine().trim()));

        if (s instanceof SachGiaoKhoa sgk) {
            System.out.print("Tình trạng mới (moi/cu): ");
            sgk.setTinhTrang(sc.nextLine().trim());
        } else if (s instanceof SachThamKhao stk) {
            System.out.print("Thuế mới: ");
            stk.setThue(Double.parseDouble(sc.nextLine().trim()));
        }
    }

    public double tinhTongThanhTien() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void thongKeSoLuong() {
        int soSGK = 0, soSTK = 0;
        double tongSGK = 0, tongSTK = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                soSGK++;
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                soSTK++;
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.printf(">> Sách giáo khoa : %d đầu sách | Tổng tiền: %,.0f VNĐ%n", soSGK, tongSGK);
        System.out.printf(">> Sách tham khảo : %d đầu sách | Tổng tiền: %,.0f VNĐ%n", soSTK, tongSTK);
        System.out.printf(">> TỔNG TẤT CẢ    : %d đầu sách | Tổng tiền: %,.0f VNĐ%n", danhSach.size(), (tongSGK + tongSTK));
    }
    public double tinhTBDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new ArithmeticException("Không có sách tham khảo nào để tính trung bình!");
        }
        return tongDonGia / dem;
    }

    // Bổ sung theo Cột 3 Danhgiahocphanlthdt.docx: Xuất sách giáo khoa theo nhà xuất bản
    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                s.hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay) {
            throw new NoSuchElementException("Không tìm thấy Sách giáo khoa của NXB: " + nxb);
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        danhSach.clear();
        File file = new File(tenFile);
        if (!file.exists()) {
            throw new FileNotFoundException("Không tìm thấy file: " + tenFile);
        }

        int dongSo = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                dongSo++;
                line = line.trim();
                if (line.isEmpty()) continue;

                try {
                    String[] p = line.split(";");
                    if (p.length != 8) {
                        throw new IllegalArgumentException("Sai số lượng trường (cần 8 trường).");
                    }
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String ten = p[2].trim();
                    String nxb = p[3].trim();
                    String ngay = p[4].trim();
                    double gia = Double.parseDouble(p[5].trim());
                    int sl = Integer.parseInt(p[6].trim());

                    if (loai.equalsIgnoreCase("SGK")) {
                        themSach(new SachGiaoKhoa(ma, ten, nxb, ngay, gia, sl, p[7].trim()));
                    } else if (loai.equalsIgnoreCase("STK")) {
                        themSach(new SachThamKhao(ma, ten, nxb, ngay, gia, sl, Double.parseDouble(p[7].trim())));
                    } else {
                        throw new IllegalArgumentException("Loại sách không hợp lệ: " + loai);
                    }
                } catch (Exception e) {
                    System.out.println("!! Bỏ qua dòng " + dongSo + " bị lỗi: " + e.getMessage());
                }
            }
        }
    }
}