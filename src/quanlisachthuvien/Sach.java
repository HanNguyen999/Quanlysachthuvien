package quanlisachthuvien;

import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private String ngayNhap;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, String ngayNhap, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        this.ngayNhap = ngayNhap;
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    // Getter và Setter
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Đơn giá không được âm!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0!");
        }
        this.soLuong = soLuong;
    }

    // Phương thức nhập thông tin trừu tượng theo yêu cầu đề
    public abstract void nhapThongTin(Scanner sc);

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.printf("Mã: %-6s | Tên: %-20s | NXB: %-15s | Ngày nhập: %-10s | Đơn giá: %,.0f | SL: %-3d",
                maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
    }

    // Định dạng dòng để ghi file SACH.TXT
    public abstract String toFileString();
}