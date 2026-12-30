package quanlisachthuvien;

import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, int soLuong, double donGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
        setDonGia(donGia);
    }

    // Getter và Setter
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1900 đến " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0!");
        }
        this.soLuong = soLuong;
    }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Đơn giá không được âm!");
        }
        this.donGia = donGia;
    }

    // Định dạng dòng để ghi vào file SACH.TXT
    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("Mã: %-6s | Tên: %-20s | NXB: %-15s | Năm: %d | SL: %-3d | Đơn giá: %,.0f",
                maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
    }
}