package Libdiscount;
import Lib.*;
/**
 * โปรโมชั่นซื้อ 1 แถม 1
 */
public class BogoDiscountStrategy implements DiscountStrategy {

    @Override
    public double calculatePrice(CartItem item) {
        int q = item.getQuantity();
        int payQty = (q / 2) + (q % 2);
        return payQty * item.getProduct().getPrice();
    }
}
