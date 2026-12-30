package quanlisachthuvien;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu")) {
            throw new IllegalArgumentException("Tình trạng chỉ được nhập 'moi' hoặc 'cu'!");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        System.out.print("Mã sách: "); setMaSach(sc.nextLine().trim());
        System.out.print("Tên sách: "); setTenSach(sc.nextLine().trim());
        System.out.print("Nhà xuất bản: "); setNhaXuatBan(sc.nextLine().trim());
        System.out.print("Ngày nhập (dd/MM/yyyy): "); setNgayNhap(sc.nextLine().trim());
        System.out.print("Đơn giá: "); setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Số lượng: "); setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Tình trạng (moi/cu): "); setTinhTrang(sc.nextLine().trim());
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[SGK] ");
        super.hienThiThongTin();
        System.out.printf(" | Tình trạng: %-4s | Thành tiền: %,.0f VNĐ%n", tinhTrang, tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return String.format("SGK;%s;%s;%s;%s;%.0f;%d;%s",
                getMaSach(), getTenSach(), getNhaXuatBan(), getNgayNhap(),
                getDonGia(), getSoLuong(), tinhTrang);
    }
}