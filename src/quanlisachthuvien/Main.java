package quanlisachthuvien;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final DSSach ds = new DSSach();
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        ds.themSach(new SachGiaoKhoa("SGK01", "Toán 12", "Giáo Dục", 2024, 10, 25000, "moi"));
        ds.themSach(new SachGiaoKhoa("SGK02", "Vật Lý 12", "Giáo Dục", 2022, 5, 20000, "cu"));
        ds.themSach(new SachThamKhao("STK01", "Lập trình Java", "Thanh Niên", 2025, 4, 120000, 15000));

        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ THƯ VIỆN =====");
            System.out.println("1. Thêm sách (SGK / STK)");
            System.out.println("2. Hiển thị danh sách sách");
            System.out.println("3. Sửa thông tin sách theo mã");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("5. Tìm kiếm sách theo mã");
            System.out.println("6. Thống kê tổng tiền từng loại & tất cả");
            System.out.println("7. Tính trung bình đơn giá sách tham khảo");
            System.out.println("8. Xuất sách giáo khoa theo nhà xuất bản");
            System.out.println("9. Ghi danh sách ra file SACH.TXT");
            System.out.println("10. Đọc danh sách từ file SACH.TXT");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1 -> themSachTuBanPhim();
                    case 2 -> ds.hienThiTatCa();
                    case 3 -> suaSachTuBanPhim();
                    case 4 -> {
                        System.out.print("Nhập mã sách cần xóa: ");
                        ds.xoaSach(sc.nextLine());
                        System.out.println(">> Đã xóa thành công!");
                    }
                    case 5 -> {
                        System.out.print("Nhập mã sách cần tìm: ");
                        Sach s = ds.timTheoMa(sc.nextLine());
                        if (s == null) System.out.println(">> Không tìm thấy sách!");
                        else System.out.println(s);
                    }
                    case 6 -> ds.thongKeTongTien();
                    case 7 -> System.out.printf(">> TB đơn giá sách tham khảo: %,.0f VNĐ%n", ds.tinhTBDonGiaSTK());
                    case 8 -> {
                        System.out.print("Nhập tên nhà xuất bản: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                    }
                    case 9 -> {
                        ds.ghiFile(TEN_FILE);
                        System.out.println(">> Đã ghi dữ liệu vào " + TEN_FILE);
                    }
                    case 10 -> {
                        ds.docFile(TEN_FILE);
                        System.out.println(">> Đã đọc dữ liệu từ " + TEN_FILE);
                        ds.hienThiTatCa();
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

    private static void themSachTuBanPhim() {
        System.out.print("Chọn loại (1: SGK, 2: STK): ");
        int loai = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Mã sách: "); String ma = sc.nextLine();
        System.out.print("Tên sách: "); String ten = sc.nextLine();
        System.out.print("Nhà xuất bản: "); String nxb = sc.nextLine();
        System.out.print("Năm xuất bản: "); int nam = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Số lượng: "); int sl = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Đơn giá: "); double gia = Double.parseDouble(sc.nextLine().trim());

        if (loai == 1) {
            System.out.print("Tình trạng (moi/cu): "); String tt = sc.nextLine();
            ds.themSach(new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, tt));
        } else if (loai == 2) {
            System.out.print("Thuế: "); double thue = Double.parseDouble(sc.nextLine().trim());
            ds.themSach(new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue));
        } else {
            throw new IllegalArgumentException("Loại sách chỉ chọn 1 hoặc 2!");
        }
        System.out.println(">> Thêm sách thành công!");
    }

    private static void suaSachTuBanPhim() {
        System.out.print("Nhập mã sách cần sửa: "); String ma = sc.nextLine();
        System.out.print("Tên mới: "); String ten = sc.nextLine();
        System.out.print("NXB mới: "); String nxb = sc.nextLine();
        System.out.print("Năm XB mới: "); int nam = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Số lượng mới: "); int sl = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Đơn giá mới: "); double gia = Double.parseDouble(sc.nextLine().trim());

        ds.suaSach(ma, ten, nxb, nam, sl, gia);
        System.out.println(">> Cập nhật thành công!");
    }
}