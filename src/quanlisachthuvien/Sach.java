package quanlisachthuvien;

import java.time.Year;

public class Sach {
    // Yêu cầu 1: Tất cả các thuộc tính khai báo với từ khóa private
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;

    // Constructor mặc định (không tham số)
    public Sach() {
    }

    // Yêu cầu 4: Constructor có đầy đủ tham số (gọi qua setter để tận dụng kiểm tra điều kiện)
    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
    }

    // Yêu cầu 2 & 3: Đầy đủ public getters và setters kèm ràng buộc dữ liệu
    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    // Yêu cầu 3a: Kiểm tra năm xuất bản > 0 và <= năm hiện tại
    public void setNamXuatBan(int namXuatBan) {
        int currentYear = Year.now().getValue();
        if (namXuatBan > 0 && namXuatBan <= currentYear) {
            this.namXuatBan = namXuatBan;
        } else {
            System.out.println("Lỗi: Năm xuất bản (" + namXuatBan + ") không hợp lệ! Phải từ 1 đến " + currentYear + ".");
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    // Yêu cầu 3b: Kiểm tra số lượng không âm (>= 0)
    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("Lỗi: Số lượng (" + soLuong + ") không hợp lệ! Số lượng phải >= 0.");
        }
    }

    public void hienThiThongTin() {
        System.out.printf("Mã sách: %-8s | Tiêu đề: %-25s | Tác giả: %-18s | Năm XB: %-6d | Số lượng: %d\n",
                maSach, tieuDe, tacGia, namXuatBan, soLuong);
    }
}