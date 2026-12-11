package quanlisachthuvien;

import java.util.Scanner;

public abstract class Sach implements IThanhTien {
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
    public String getmaSach (){
    return maSach;
}
    public void setmasach(String maSach){
    this.maSach=maSach;
} 
    public String getngayNhap(){
    return ngayNhap;
}
    public void setmaSach(String maSach){
    this.maSach=maSach;
}
    public double getdonGia(){
    return donGia;
}
    public void setdonGia(double donGia){
        this.donGia=donGia;
    }
    public int getsoLuong(){
    return soLuong;
}
    public void setsoLuong(int soLuong){
    this.soLuong=soLuong;
}
    public String getnhaXuatBan(){
    return nhaXuatBan;
    
}
    public void setnhaXuatBan(String nhaXuatBan){
    this.nhaXuatBan=nhaXuatBan;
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
