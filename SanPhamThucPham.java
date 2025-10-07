package quanlycuahang;

public class SanPhamThucPham extends SanPham {
    private String hanSuDung;

    public SanPhamThucPham(String maSP, String tenSP, double gia, String hanSuDung) {
        super(maSP, tenSP, gia, "Thực phẩm");
        this.hanSuDung = hanSuDung;
    }
}

