package quanlycuahang;

public class SanPhamDienTu extends SanPham {
    private String imei;
    private int thoiGianBaoHanh;

    public SanPhamDienTu(String maSP, String tenSP, double gia, String imei, int thoiGianBaoHanh) {
        super(maSP, tenSP, gia, "Điện tử");
        this.imei = imei;
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }
}

