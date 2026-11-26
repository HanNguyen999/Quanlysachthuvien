package quanlisachthuvien;

import java.util.Scanner;

public class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine();
        System.out.print("Nhap ngay nhap (dd/mm/yyyy): ");
        this.ngayNhap = sc.nextLine();
        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        this.soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        this.nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.print("Ma: " + maSach + " | Ngay: " + ngayNhap
                + " | Don gia: " + donGia + " | SL: " + soLuong + " | NXB: " + nhaXuatBan);
    }

    public double tinhThanhTien() {
        return donGia * soLuong;
    }
}