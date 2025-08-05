package Libdiscount;
import Lib.*;

/**
 * กลยุทธ์การคิดราคาปกติ (ไม่มีโปรโมชั่น)
 */
public class DefaultPricingStrategy implements DiscountStrategy {

    @Override
    public double calculatePrice(CartItem item) {
        return item.getProduct().getPrice() * item.getQuantity();
    }
}
