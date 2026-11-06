import java.util.ArrayList;
import java.util.Scanner;


class Sach {
    private String tenSach;
    private int soLuong;
    private double donGia;

    public Sach(String tenSach, int soLuong, double donGia) {
        this.tenSach = tenSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getTongGiaTri() {
        return soLuong * donGia;
    }

    @Override
    public String toString() {
        return String.format("Tên sách: %-25s | Số lượng: %-5d | Đơn giá: %-10.2f | Tổng trị giá: %.2f VNĐ",
                tenSach, soLuong, donGia, getTongGiaTri());
    }
}

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Sach> dsSachBai4 = new ArrayList<>();

    public static void main(String[] args) {
        int luaChon;
        do {
            System.out.println("\n========= BÀI TẬP MẢNG VÀ LIST TRONG JAVA =========");
            System.out.println("1. Bài 1: Thao tác mảng int[] soLuong");
            System.out.println("2. Bài 2: Thao tác ArrayList<String> mã sách");
            System.out.println("3. Bài 3: Quản lý ArrayList<String> danhSachSach");
            System.out.println("4. Bài 4: Menu Quản Lý Sách Hoàn Chỉnh (OOP)");
            System.out.println("0. Thoát chương trình");
            System.out.println("====================================================");
            System.out.print("Vui lòng chọn bài tập (0-4): ");
            luaChon = sc.nextInt();
            sc.nextLine(); // Đọc bỏ dòng thừa

            switch (luaChon) {
                case 1 -> chayBai1();
                case 2 -> chayBai2();
                case 3 -> chayBai3();
                case 4 -> chayBai4();
                case 0 -> System.out.println("Đã kết thúc chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        } while (luaChon != 0);
    }

        private static void chayBai1() {
        System.out.println("\n--- BÀI 1: THAO TÁC MẢNG SỐ LƯỢNG SÁCH ---");
        int[] soLuong = new int[5];

        for (int i = 0; i < soLuong.length; i++) {
            System.out.print("Nhập số lượng cho cuốn sách thứ " + (i + 1) + ": ");
            soLuong[i] = sc.nextInt();
        }

        System.out.print("\n-> Danh sách số lượng vừa nhập: ");
        for (int sl : soLuong) {
            System.out.print(sl + " ");
        }
        System.out.println();

        int tong = 0;
        int max = soLuong[0];
        for (int sl : soLuong) {
            tong += sl;
            if (sl > max) {
                max = sl;
            }
        }

        System.out.println("-> Tổng số lượng sách: " + tong);
        System.out.println("-> Số lượng lớn nhất: " + max);
    }

   
    private static void chayBai2() {
        System.out.println("\n--- BÀI 2: LƯU TRỮ VÀ THAO TÁC MÃ SÁCH ---");
        ArrayList<String> dsMaSach = new ArrayList<>();

        System.out.print("Nhập số lượng mã sách muốn thêm ban đầu: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập mã sách thứ " + (i + 1) + ": ");
            dsMaSach.add(sc.nextLine().trim());
        }

        System.out.println("\n-> Danh sách mã sách: " + dsMaSach);

        System.out.print("\nNhập mã sách cần tìm: ");
        String maTim = sc.nextLine().trim();
        if (dsMaSach.contains(maTim)) {
            System.out.println("=> Kết quả: Đã tìm thấy mã sách '" + maTim + "' trong danh sách.");
        } else {
            System.out.println("=> Kết quả: Không tìm thấy mã sách '" + maTim + "'.");
        }

        System.out.print("\nNhập mã sách cần xóa: ");
        String maXoa = sc.nextLine().trim();
        if (dsMaSach.remove(maXoa)) {
            System.out.println("=> Đã xóa thành công mã sách '" + maXoa + "'.");
        } else {
            System.out.println("=> Không tìm thấy mã sách '" + maXoa + "' để xóa.");
        }

        System.out.println("-> Danh sách mã sách hiện tại: " + dsMaSach);
    }

 
    private static void chayBai3() {
        System.out.println("\n--- BÀI 3: QUẢN LÝ THÔNG TIN SÁCH ---");
        ArrayList<String> danhSachSach = new ArrayList<>();
        danhSachSach.add("Lập trình Java Cơ Bản");
        danhSachSach.add("Cấu trúc Dữ liệu & Giải thuật");
        danhSachSach.add("Cơ sở Dữ liệu SQL Server");

        int chon;
        do {
            System.out.println("\n--- MENU BÀI 3 ---");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị danh sách sách");
            System.out.println("3. Tìm sách");
            System.out.println("4. Sửa sách");
            System.out.println("5. Xóa sách");
            System.out.println("0. Quay lại Menu chính");
            System.out.print("Chọn thao tác: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1 -> {
                    System.out.print("Nhập tên sách cần thêm: ");
                    String ten = sc.nextLine().trim();
                    danhSachSach.add(ten);
                    System.out.println("=> Thêm thành công!");
                }
                case 2 -> {
                    System.out.println("\nDanh sách sách:");
                    for (int i = 0; i < danhSachSach.size(); i++) {
                        System.out.println((i + 1) + ". " + danhSachSach.get(i));
                    }
                }
                case 3 -> {
                    System.out.print("Nhập tên sách cần tìm: ");
                    String kw = sc.nextLine().trim().toLowerCase();
                    boolean timThay = false;
                    for (String s : danhSachSach) {
                        if (s.toLowerCase().contains(kw)) {
                            System.out.println("-> Tìm thấy: " + s);
                            timThay = true;
                        }
                    }
                    if (!timThay) System.out.println("=> Không tìm thấy sách phù hợp.");
                }
                case 4 -> {
                    System.out.print("Nhập vị trí sách cần sửa (1 - " + danhSachSach.size() + "): ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idx >= 0 && idx < danhSachSach.size()) {
                        System.out.print("Nhập tên sách mới: ");
                        String tenMoi = sc.nextLine().trim();
                        danhSachSach.set(idx, tenMoi);
                        System.out.println("=> Cập nhật thành công!");
                    } else {
                        System.out.println("=> Vị trí không hợp lệ!");
                    }
                }
                case 5 -> {
                    System.out.print("Nhập vị trí sách cần xóa (1 - " + danhSachSach.size() + "): ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idx >= 0 && idx < danhSachSach.size()) {
                        danhSachSach.remove(idx);
                        System.out.println("=> Đã xóa thành công!");
                    } else {
                        System.out.println("=> Vị trí không hợp lệ!");
                    }
                }
            }
        } while (chon != 0);
    }

    
    private static void chayBai4() {
        int choice;
        do {
            System.out.println("\n================ QUẢN LÝ THƯ VIỆN SÁCH (BÀI 4) ================");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị sách");
            System.out.println("3. Tìm sách");
            System.out.println("4. Xóa sách");
            System.out.println("5. Sửa sách");
            System.out.println("6. Tính tổng số lượng");
            System.out.println("7. Tính tổng giá trị");
            System.out.println("8. Thoát bài 4");
            System.out.println("=================================================================");
            System.out.print("Chọn chức năng (1-8): ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Nhập tên sách: ");
                    String ten = sc.nextLine().trim();
                    System.out.print("Nhập số lượng: ");
                    int sl = sc.nextInt();
                    System.out.print("Nhập đơn giá: ");
                    double gia = sc.nextDouble();
                    sc.nextLine();
                    dsSachBai4.add(new Sach(ten, sl, gia));
                    System.out.println("=> Thêm sách vào hệ thống thành công!");
                }
                case 2 -> {
                    if (dsSachBai4.isEmpty()) {
                        System.out.println("=> Danh sách sách đang trống!");
                    } else {
                        System.out.println("\n--- DANH SÁCH SÁCH HIỆN CÓ ---");
                        for (int i = 0; i < dsSachBai4.size(); i++) {
                            System.out.println((i + 1) + ". " + dsSachBai4.get(i));
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Nhập tên sách cần tìm: ");
                    String kw = sc.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (Sach s : dsSachBai4) {
                        if (s.getTenSach().toLowerCase().contains(kw)) {
                            System.out.println("-> " + s);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("=> Không tìm thấy sách nào phù hợp.");
                }
                case 4 -> {
                    System.out.print("Nhập vị trí sách cần xóa (tính từ 1): ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idx >= 0 && idx < dsSachBai4.size()) {
                        dsSachBai4.remove(idx);
                        System.out.println("=> Xóa thành công!");
                    } else {
                        System.out.println("=> Vị trí không tồn tại!");
                    }
                }
                case 5 -> {
                    System.out.print("Nhập vị trí sách cần sửa (tính từ 1): ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idx >= 0 && idx < dsSachBai4.size()) {
                        Sach s = dsSachBai4.get(idx);
                        System.out.print("Nhập tên mới (bỏ trống nếu giữ nguyên): ");
                        String tenMoi = sc.nextLine().trim();
                        if (!tenMoi.isEmpty()) s.setTenSach(tenMoi);

                        System.out.print("Nhập số lượng mới (-1 nếu giữ nguyên): ");
                        int slMoi = sc.nextInt();
                        if (slMoi >= 0) s.setSoLuong(slMoi);

                        System.out.print("Nhập đơn giá mới (-1 nếu giữ nguyên): ");
                        double giaMoi = sc.nextDouble();
                        sc.nextLine();
                        if (giaMoi >= 0) s.setDonGia(giaMoi);

                        System.out.println("=> Cập nhật thành công!");
                    } else {
                        System.out.println("=> Vị trí không hợp lệ!");
                    }
                }
                case 6 -> {
                    int tongSL = 0;
                    for (Sach s : dsSachBai4) {
                        tongSL += s.getSoLuong();
                    }
                    System.out.println("=> Tổng số lượng tất cả các cuốn sách: " + tongSL);
                }
                case 7 -> {
                    double tongGiaTri = 0;
                    for (Sach s : dsSachBai4) {
                        tongGiaTri += s.getTongGiaTri();
                    }
                    System.out.printf("=> Tổng giá trị toàn bộ kho sách: %.2f VNĐ\n", tongGiaTri);
                }
                case 8 -> System.out.println("Quay lại menu chính.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 8);
    }
}