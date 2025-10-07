package quanlycuahang;

import java.util.ArrayList;

public class DonHang {
    private String maDonHang;
    private String tenKhachHang;
    private ArrayList<SanPham> danhSachSanPham;

    public DonHang(String maDonHang, String tenKhachHang) {
        this.maDonHang = maDonHang;
        this.tenKhachHang = tenKhachHang;
        this.danhSachSanPham = new ArrayList<>();
    }

    public void themSanPham(SanPham sp) {
        danhSachSanPham.add(sp);
    }

    public double tinhTongTien() {
        double tong = 0;
        for (SanPham sp : danhSachSanPham) {
            tong += sp.getGia();
        }
        return tong;
    }

    public void hienThiDonHang() {
        System.out.println("\nMã đơn hàng: " + maDonHang);
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Danh sách sản phẩm:");
        for (SanPham sp : danhSachSanPham) {
            sp.display();
        }
        System.out.println("Tổng tiền: " + tinhTongTien() + " VNĐ");
    }

    public void checkout(PaymentMethod paymentMethod) {
        paymentMethod.pay(tinhTongTien(), tenKhachHang);
    }
}
