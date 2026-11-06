import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Lớp Sach định nghĩa thông tin sách
class Sach {
    private String maSach;
    private String tenSach;
    private double giaBan;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double giaBan, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    // Tính tổng giá trị của đầu sách (Đơn giá * Số lượng)
    public double getTongGiaTri() {
        return giaBan * soLuong;
    }

    @Override
    public String toString() {
        return String.format("Mã: %-8s | Tên: %-25s | Giá: %-10.2f | Số lượng: %-5d | Tổng giá trị: %.2f",
                maSach, tenSach, giaBan, soLuong, getTongGiaTri());
    }
}

// Lớp Main chứa chương trình chính và các chức năng thực hành
public class Main {
    private static List<Sach> dsSach = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int chon;
        // Bài 3: Menu lặp liên tục cho đến khi chọn 0 (Thoát)[cite: 1]
        do {
            hienThiMenu();
            System.out.print("Nhập lựa chọn của bạn (0-4): ");
            while (!scanner.hasNextInt()) {
                System.out.print("Vui lòng nhập số hợp lệ: ");
                scanner.next();
            }
            chon = scanner.nextInt();
            scanner.nextLine(); // Xóa bộ nhớ đệm bàn phím

            switch (chon) {
                case 1:
                    nhapDanhSachSach(); // Bài 1: Nhập n sách bằng vòng lập[cite: 1]
                    break;
                case 2:
                    tinhTongSoLuongVaGiaTri(); // Bài 2: Tính tổng số lượng và tổng giá trị[cite: 1]
                    break;
                case 3:
                    hienThiDanhSach();
                    break;
                case 4:
                    timSachTheoMa(); // Bài 4: Tìm sách theo mã[cite: 1]
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
            System.out.println();
        } while (chon != 0);
    }

    private static void hienThiMenu() {
        System.out.println("================ QUẢN LÝ THƯ VIỆN SÁCH ================");
        System.out.println("1. Nhập n sách bằng vòng lập (Bài 1)");
        System.out.println("2. Tính tổng số lượng và tổng giá trị sách (Bài 2)");
        System.out.println("3. Hiển thị danh sách sách");
        System.out.println("4. Tìm sách theo mã (Bài 4)");
        System.out.println("0. Thoát chương trình (Bài 3)");
        System.out.println("======================================================");
    }

    // Bài 1: Nhập n sách bằng vòng lặp[cite: 1]
    private static void nhapDanhSachSach() {
        System.out.print("Nhập số lượng sách cần thêm (n): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin cho cuốn sách thứ " + (i + 1) + " ---");
            System.out.print("Mã sách: ");
            String ma = scanner.nextLine();

            System.out.print("Tên sách: ");
            String ten = scanner.nextLine();

            System.out.print("Giá bán: ");
            double gia = scanner.nextDouble();

            System.out.print("Số lượng: ");
            int soLuong = scanner.nextInt();
            scanner.nextLine();

            dsSach.add(new Sach(ma, ten, gia, soLuong));
        }
        System.out.println("=> Đã thêm thành công " + n + " cuốn sách vào danh sách!");
    }

    // Bài 2: Tính tổng số lượng và tổng giá trị sách[cite: 1]
    private static void tinhTongSoLuongVaGiaTri() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }

        int tongSoLuong = 0;
        double tongGiaTri = 0;

        for (Sach s : dsSach) {
            tongSoLuong += s.getSoLuong();
            tongGiaTri += s.getTongGiaTri();
        }

        System.out.println("\n--- THỐNG KÊ THƯ VIỆN ---");
        System.out.println("Tổng số lượng sách: " + tongSoLuong + " cuốn");
        System.out.printf("Tổng giá trị sách: %.2f VNĐ\n", tongGiaTri);
    }

    // Bài 4: Tìm sách theo mã[cite: 1]
    private static void timSachTheoMa() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }

        System.out.print("Nhập mã sách cần tìm: ");
        String maTim = scanner.nextLine();

        boolean timThay = false;
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maTim)) {
                System.out.println("\n=> Kết quả tìm kiếm:");
                System.out.println(s);
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("=> Không tìm thấy sách nào có mã: " + maTim);
        }
    }

    // Hiển thị toàn bộ danh sách sách
    private static void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }

        System.out.println("\n--- DANH SÁCH SÁCH HIỆN CÓ ---");
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }
}import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Lớp Sach định nghĩa thông tin sách
class Sach {
    private String maSach;
    private String tenSach;
    private double giaBan;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double giaBan, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    // Tính tổng giá trị của đầu sách (Đơn giá * Số lượng)
    public double getTongGiaTri() {
        return giaBan * soLuong;
    }

    @Override
    public String toString() {
        return String.format("Mã: %-8s | Tên: %-25s | Giá: %-10.2f | Số lượng: %-5d | Tổng giá trị: %.2f",
                maSach, tenSach, giaBan, soLuong, getTongGiaTri());
    }
}

// Lớp Main chứa chương trình chính và các chức năng thực hành
public class Main {
    private static List<Sach> dsSach = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int chon;
        // Bài 3: Menu lặp liên tục cho đến khi chọn 0 (Thoát)[cite: 1]
        do {
            hienThiMenu();
            System.out.print("Nhập lựa chọn của bạn (0-4): ");
            while (!scanner.hasNextInt()) {
                System.out.print("Vui lòng nhập số hợp lệ: ");
                scanner.next();
            }
            chon = scanner.nextInt();
            scanner.nextLine(); // Xóa bộ nhớ đệm bàn phím

            switch (chon) {
                case 1:
                    nhapDanhSachSach(); // Bài 1: Nhập n sách bằng vòng lập[cite: 1]
                    break;
                case 2:
                    tinhTongSoLuongVaGiaTri(); // Bài 2: Tính tổng số lượng và tổng giá trị[cite: 1]
                    break;
                case 3:
                    hienThiDanhSach();
                    break;
                case 4:
                    timSachTheoMa(); // Bài 4: Tìm sách theo mã[cite: 1]
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
            System.out.println();
        } while (chon != 0);
    }

    private static void hienThiMenu() {
        System.out.println("================ QUẢN LÝ THƯ VIỆN SÁCH ================");
        System.out.println("1. Nhập n sách bằng vòng lập (Bài 1)");
        System.out.println("2. Tính tổng số lượng và tổng giá trị sách (Bài 2)");
        System.out.println("3. Hiển thị danh sách sách");
        System.out.println("4. Tìm sách theo mã (Bài 4)");
        System.out.println("0. Thoát chương trình (Bài 3)");
        System.out.println("======================================================");
    }

    // Bài 1: Nhập n sách bằng vòng lặp[cite: 1]
    private static void nhapDanhSachSach() {
        System.out.print("Nhập số lượng sách cần thêm (n): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin cho cuốn sách thứ " + (i + 1) + " ---");
            System.out.print("Mã sách: ");
            String ma = scanner.nextLine();

            System.out.print("Tên sách: ");
            String ten = scanner.nextLine();

            System.out.print("Giá bán: ");
            double gia = scanner.nextDouble();

            System.out.print("Số lượng: ");
            int soLuong = scanner.nextInt();
            scanner.nextLine();

            dsSach.add(new Sach(ma, ten, gia, soLuong));
        }
        System.out.println("=> Đã thêm thành công " + n + " cuốn sách vào danh sách!");
    }

    // Bài 2: Tính tổng số lượng và tổng giá trị sách[cite: 1]
    private static void tinhTongSoLuongVaGiaTri() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }

        int tongSoLuong = 0;
        double tongGiaTri = 0;

        for (Sach s : dsSach) {
            tongSoLuong += s.getSoLuong();
            tongGiaTri += s.getTongGiaTri();
        }

        System.out.println("\n--- THỐNG KÊ THƯ VIỆN ---");
        System.out.println("Tổng số lượng sách: " + tongSoLuong + " cuốn");
        System.out.printf("Tổng giá trị sách: %.2f VNĐ\n", tongGiaTri);
    }

    // Bài 4: Tìm sách theo mã[cite: 1]
    private static void timSachTheoMa() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }

        System.out.print("Nhập mã sách cần tìm: ");
        String maTim = scanner.nextLine();

        boolean timThay = false;
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maTim)) {
                System.out.println("\n=> Kết quả tìm kiếm:");
                System.out.println(s);
                timThay = true;
                break;
            }
        }

        if (!timThay) {
            System.out.println("=> Không tìm thấy sách nào có mã: " + maTim);
        }
    }

    // Hiển thị toàn bộ danh sách sách
    private static void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }

        System.out.println("\n--- DANH SÁCH SÁCH HIỆN CÓ ---");
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }
}