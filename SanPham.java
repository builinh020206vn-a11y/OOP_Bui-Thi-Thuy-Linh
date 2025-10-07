package quanlycuahang;

public class SanPham {
    private String maSP;
    private String tenSP;
    private double gia;
    private String loaiSP;

    public SanPham(String maSP, String tenSP, double gia, String loaiSP) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
        this.loaiSP = loaiSP;
    }

    public double getGia() {
        return gia;
    }

    public void display() {
        System.out.println("- " + tenSP + " (" + loaiSP + "): " + gia + " VNĐ");
    }
}
