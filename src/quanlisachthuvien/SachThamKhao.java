package quanlisachthuvien;

import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        double donGia, int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thuế không được âm!");
        }
        this.thue = thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        System.out.print("Mã sách: "); setMaSach(sc.nextLine().trim());
        System.out.print("Tên sách: "); setTenSach(sc.nextLine().trim());
        System.out.print("Nhà xuất bản: "); setNhaXuatBan(sc.nextLine().trim());
        System.out.print("Ngày nhập (dd/MM/yyyy): "); setNgayNhap(sc.nextLine().trim());
        System.out.print("Đơn giá: "); setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Số lượng: "); setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Thuế: "); setThue(Double.parseDouble(sc.nextLine().trim()));
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[STK] ");
        super.hienThiThongTin();
        System.out.printf(" | Thuế: %,.0f | Thành tiền: %,.0f VNĐ%n", thue, tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return String.format("STK;%s;%s;%s;%s;%.0f;%d;%.0f",
                getMaSach(), getTenSach(), getNhaXuatBan(), getNgayNhap(),
                getDonGia(), getSoLuong(), thue);
    }
}