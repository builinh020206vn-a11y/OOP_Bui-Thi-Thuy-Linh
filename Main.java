package quanlycuahang;

public class Main {
    public static void main(String[] args) {
        SanPham sp1 = new SanPhamThucPham("TP01", "Sữa tươi Vinamilk", 35000, "31/12/2025");
        SanPham sp2 = new SanPhamThucPham("TP02", "Bánh quy AFC", 25000, "15/09/2026");
        SanPham sp3 = new SanPhamDienTu("DT01", "Điện thoại Samsung", 15000000, "IMEI123456", 12);

        DonHang dh = new DonHang("DH001", "Nguyễn Văn A");
        dh.themSanPham(sp1);
        dh.themSanPham(sp2);
        dh.themSanPham(sp3);


        dh.hienThiDonHang();
        PaymentMethod cash = new CashPayment();
        dh.checkout(cash);
    }
}

