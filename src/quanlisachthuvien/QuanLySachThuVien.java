
package quanlisachthuvien;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySachThuVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> dsSach = new ArrayList<>();

        System.out.print("Nhap so luong sach can quan ly: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai sach (1 - Sach Giao Khoa | 2 - Sach Tham Khao): ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }
            s.nhap(sc);
            dsSach.add(s);
        }

        System.out.println("\n=== DANH SACH CAC LOAI SACH ===");
        for (Sach s : dsSach) {
            s.xuat();
        }

        double tongTienSGK = 0;
        double tongTienSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.donGia;
                demSTK++;
            }
        }
        double tongTatCaSach = tongTienSGK + tongTienSTK;
        System.out.println("\n=== THONG KE ===");
        System.out.println("Tong thanh tien Sach Giao Khoa: " + tongTienSGK);
        System.out.println("Tong thanh tien Sach Tham Khao: " + tongTienSTK);
        System.out.println("Tong thanh tien tat ca cac cuon sach: " + tongTatCaSach);

        if (demSTK > 0) {
            System.out.println("Trung binh cong don gia Sach Tham Khao: " + (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Khong co Sach Tham Khao nao trong danh sach!");
        }

        System.out.print("\nNhap ten nha xuat ban X can tim SGK: ");
        String nxbX = sc.nextLine();
        System.out.println("=== SACH GIAO KHOA CUA NXB " + nxbX + " ===");
        boolean timThay = false;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.nhaXuatBan.equalsIgnoreCase(nxbX)) {
                s.xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay Sach Giao Khoa nao cua NXB " + nxbX);
        }
     
           
    }
}