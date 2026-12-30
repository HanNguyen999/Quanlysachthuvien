package quanlisachthuvien;

import java.io.*;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    // Kiểm tra mã sách tồn tại
    public Sach timTheoMa(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        return null;
    }

    // Thêm sách (kiểm tra trùng mã)
    public void themSach(Sach s) {
        if (timTheoMa(s.getMaSach()) != null) {
            throw new IllegalArgumentException("Mã sách '" + s.getMaSach() + "' đã tồn tại!");
        }
        danhSach.add(s);
    }

    // Xóa sách (ném ngoại lệ nếu không tìm thấy)
    public void xoaSach(String maSach) {
        Sach s = timTheoMa(maSach);
        if (s == null) {
            throw new NoSuchElementException("Không tìm thấy sách có mã: " + maSach);
        }
        danhSach.remove(s);
    }

    // Sửa thông tin chung của sách
    public void suaSach(String maSach, String tenMoi, String nxbMoi, int namMoi, int slMoi, double giaMoi) {
        Sach s = timTheoMa(maSach);
        if (s == null) {
            throw new NoSuchElementException("Không tìm thấy sách có mã: " + maSach);
        }
        s.setTenSach(tenMoi);
        s.setNhaXuatBan(nxbMoi);
        s.setNamXuatBan(namMoi);
        s.setSoLuong(slMoi);
        s.setDonGia(giaMoi);
    }

    // Hiển thị tất cả sách (áp dụng đa hình qua toString())
    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println(">> Danh sách sách hiện đang trống.");
            return;
        }
        for (Sach s : danhSach) {
            System.out.println(s.toString());
        }
    }

    // Thống kê tổng tiền từng loại và tổng tất cả
    public void thongKeTongTien() {
        double tongSGK = 0, tongSTK = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.printf(">> Tổng tiền Sách giáo khoa : %,.0f VNĐ%n", tongSGK);
        System.out.printf(">> Tổng tiền Sách tham khảo : %,.0f VNĐ%n", tongSTK);
        System.out.printf(">> TỔNG TIỀN TẤT CẢ SÁCH    : %,.0f VNĐ%n", (tongSGK + tongSTK));
    }

    // Tính trung bình cộng đơn giá sách tham khảo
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

    // Xuất sách giáo khoa theo nhà xuất bản
    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            throw new NoSuchElementException("Không tìm thấy Sách giáo khoa của NXB: " + nxb);
        }
    }

    // Ghi dữ liệu vào file SACH.TXT bằng FileWriter, BufferedWriter
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // Đọc dữ liệu từ file SACH.TXT bằng FileReader, BufferedReader và kiểm tra dữ liệu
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
                        throw new IllegalArgumentException("Sai số lượng trường dữ liệu (cần 8 trường).");
                    }

                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String ten = p[2].trim();
                    String nxb = p[3].trim();
                    int nam = Integer.parseInt(p[4].trim());
                    int sl = Integer.parseInt(p[5].trim());
                    double gia = Double.parseDouble(p[6].trim());

                    if (loai.equalsIgnoreCase("SGK")) {
                        String tinhTrang = p[7].trim();
                        themSach(new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, tinhTrang));
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[7].trim());
                        themSach(new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue));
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