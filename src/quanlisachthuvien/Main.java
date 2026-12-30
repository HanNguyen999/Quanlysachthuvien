package quanlisachthuvien;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final DSSach ds = new DSSach();
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // Dữ liệu mẫu ban đầu
        ds.themSach(new SachGiaoKhoa("SGK01", "Toán 12", "Giáo Dục", "01/09/2026", 25000, 10, "moi"));
        ds.themSach(new SachGiaoKhoa("SGK02", "Vật Lý 12", "Giáo Dục", "05/09/2026", 20000, 5, "cu"));
        ds.themSach(new SachThamKhao("STK01", "Lập trình Java", "Thanh Niên", "10/09/2026", 120000, 4, 15000));

        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ SÁCH THƯ VIỆN =====");
            System.out.println("1. Thêm sách giáo khoa / sách tham khảo");
            System.out.println("2. Hiển thị danh sách sách");
            System.out.println("3. Tìm kiếm sách theo mã");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("5. Cập nhật thông tin sách theo mã");
            System.out.println("6. Tính tổng thành tiền tất cả sách");
            System.out.println("7. Thống kê số lượng SGK và STK");
            System.out.println("8. Ghi danh sách ra file SACH.TXT");
            System.out.println("9. Đọc danh sách từ file SACH.TXT");
            System.out.println("10. Tính trung bình đơn giá sách tham khảo");
            System.out.println("11. Xuất sách giáo khoa theo nhà xuất bản");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1 -> {
                        System.out.print("Chọn loại (1: SGK, 2: STK): ");
                        int loai = Integer.parseInt(sc.nextLine().trim());
                        Sach s;
                        if (loai == 1) {
                            s = new SachGiaoKhoa();
                        } else if (loai == 2) {
                            s = new SachThamKhao();
                        } else {
                            throw new IllegalArgumentException("Chỉ chọn 1 hoặc 2!");
                        }
                        s.nhapThongTin(sc);
                        ds.themSach(s);
                        System.out.println(">> Thêm sách thành công!");
                    }
                    case 2 -> ds.hienThiDanhSach();
                    case 3 -> {
                        System.out.print("Nhập mã sách cần tìm: ");
                        Sach s = ds.timTheoMa(sc.nextLine());
                        if (s == null) System.out.println(">> Không tìm thấy sách!");
                        else s.hienThiThongTin();
                    }
                    case 4 -> {
                        System.out.print("Nhập mã sách cần xóa: ");
                        ds.xoaTheoMa(sc.nextLine());
                        System.out.println(">> Đã xóa thành công!");
                    }
                    case 5 -> {
                        System.out.print("Nhập mã sách cần cập nhật: ");
                        ds.capNhatTheoMa(sc.nextLine(), sc);
                        System.out.println(">> Cập nhật thành công!");
                    }
                    case 6 -> System.out.printf(">> TỔNG THÀNH TIỀN TẤT CẢ SÁCH: %,.0f VNĐ%n", ds.tinhTongThanhTien());
                    case 7 -> ds.thongKeSoLuong();
                    case 8 -> {
                        ds.ghiFile(TEN_FILE);
                        System.out.println(">> Đã ghi dữ liệu vào " + TEN_FILE);
                    }
                    case 9 -> {
                        ds.docFile(TEN_FILE);
                        System.out.println(">> Đã đọc dữ liệu từ " + TEN_FILE);
                        ds.hienThiDanhSach();
                    }
                    case 10 -> System.out.printf(">> Trung bình đơn giá sách tham khảo: %,.0f VNĐ%n", ds.tinhTBDonGiaSTK());
                    case 11 -> {
                        System.out.print("Nhập tên nhà xuất bản: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                    }
                    case 0 -> System.out.println("Đã thoát chương trình.");
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.out.println("!! Lỗi: Vui lòng nhập đúng định dạng số.");
                chon = -1;
            } catch (Exception e) {
                System.out.println("!! Lỗi: " + e.getMessage());
                chon = -1;
            }
        } while (chon != 0);
    }
}