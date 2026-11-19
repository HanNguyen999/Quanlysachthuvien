package quanlisachthuvien;

public class Test {
    public static void main(String[] args) {
        // 1. Tạo đối tượng bằng constructor đầy đủ tham số hợp lệ
        Sach s1 = new Sach("S001", "Lập trình Java OOP", "Nguyễn Văn A", 2024, 15);
        System.out.println("--- Thông tin sách hợp lệ ---");
        s1.hienThiThongTin();

        // 2. Kiểm tra tính năng chặn dữ liệu sai của setter (Yêu cầu 3)
        System.out.println("\n--- Kiểm tra gán dữ liệu không hợp lệ ---");
        s1.setNamXuatBan(2030); // Vượt quá năm hiện tại -> Báo lỗi và giữ nguyên 2024
        s1.setSoLuong(-5);       // Số âm -> Báo lỗi và giữ nguyên 15

        System.out.println("\n--- Thông tin sách sau khi thử gán sai ---");
        s1.hienThiThongTin();
    }
}