package Libdiscount;

import Lib.CartItem;

/**
 * อินเตอร์เฟซสำหรับกลยุทธ์การคิดราคาสินค้า
 */
public interface DiscountStrategy {
    /**
     * คำนวณราคาสุทธิของสินค้าโดยใช้โปรโมชั่น
     * @param item รายการสินค้า
     * @return ราคาหลังหักส่วนลด
     */
    double calculatePrice(CartItem item);
}
