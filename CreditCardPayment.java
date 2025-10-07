package quanlycuahang;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String tenKhachHang) {
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Tổng tiền: " + amount + " VNĐ");
        System.out.println("Thanh toán bằng thẻ tín dụng thành công.");
    }
}

