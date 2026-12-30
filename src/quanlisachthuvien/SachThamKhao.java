package quanlisachthuvien;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        int soLuong, double donGia, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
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
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return String.format("STK;%s;%s;%s;%d;%d;%.0f;%.0f",
                getMaSach(), getTenSach(), getNhaXuatBan(), getNamXuatBan(),
                getSoLuong(), getDonGia(), thue);
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString() +
                String.format(" | Thuế: %,.0f | Thành tiền: %,.0f VNĐ", thue, tinhThanhTien());
    }
}