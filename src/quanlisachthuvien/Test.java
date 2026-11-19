/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlisachthuvien;

/**
 *
 * @author LENOVO V15 G2 ITL
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        // Yêu cầu 4: Tạo và quản lý danh sách Sach bằng ArrayList
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // Yêu cầu 3: Tạo các đối tượng từ lớp Sach và thêm vào ArrayList
        Sach s1 = new Sach("S001", "Lập trình hướng đối tượng", "Nguyễn Văn A", 2023, 15);
        Sach s2 = new Sach("S002", "Cấu trúc dữ liệu & Giải thuật", "Trần Thị B", 2022, 10);
        Sach s3 = new Sach("S003", "Cơ sở dữ liệu SQL Server", "Lê Văn C", 2024, 20);

        danhSachSach.add(s1);
        danhSachSach.add(s2);
        danhSachSach.add(s3);

        // Nhập thêm 1 cuốn sách mới từ bàn phím
        System.out.println("--- NHẬP THÊM SÁCH MỚI ---");
        System.out.print("Nhập mã sách: ");
        String ma = sc.nextLine();
        System.out.print("Nhập tiêu đề: ");
        String tieuDe = sc.nextLine();
        System.out.print("Nhập tác giả: ");
        String tacGia = sc.nextLine();
        System.out.print("Nhập năm xuất bản: ");
        int namXB = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        Sach s4 = new Sach(ma, tieuDe, tacGia, namXB, soLuong);
        danhSachSach.add(s4);

        // Duyệt danh sách và in thông tin toàn bộ sách ra màn hình
        System.out.println("\n==================== DANH SÁCH SÁCH TRONG THƯ VIỆN ====================");
        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }
        
        sc.close();
    }
}