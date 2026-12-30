package quanlisachthuvien;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        int soLuong, double donGia, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu")) {
            throw new IllegalArgumentException("Tình trạng sách giáo khoa chỉ được nhập 'moi' hoặc 'cu'!");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return String.format("SGK;%s;%s;%s;%d;%d;%.0f;%s",
                getMaSach(), getTenSach(), getNhaXuatBan(), getNamXuatBan(),
                getSoLuong(), getDonGia(), tinhTrang);
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString() +
                String.format(" | Tình trạng: %-4s | Thành tiền: %,.0f VNĐ", tinhTrang, tinhThanhTien());
    }
}