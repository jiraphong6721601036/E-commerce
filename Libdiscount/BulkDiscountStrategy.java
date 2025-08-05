package Libdiscount;
import Lib.*;

/**
 * โปรโมชั่นลดราคาตามจำนวนที่ซื้อ
 */
public class BulkDiscountStrategy implements DiscountStrategy {
    private final int minimumQuantity;
    private final double discountPercentage;

    /**
     * สร้างกลยุทธ์ลดราคาตามจำนวน
     * @param minimumQuantity จำนวนขั้นต่ำ
     * @param discountPercentage เปอร์เซ็นต์ส่วนลด (0-1)
     */
    public BulkDiscountStrategy(int minimumQuantity, double discountPercentage) {
        this.minimumQuantity = minimumQuantity;
        this.discountPercentage = discountPercentage ;
    }

    @Override
    public double calculatePrice(CartItem item) {
        int q = item.getQuantity();
        double price = item.getProduct().getPrice() * q;
        if (q >= minimumQuantity) {
            return price * (1.0 - discountPercentage);
        }
        return price;
    }
}
