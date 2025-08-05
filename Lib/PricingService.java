package Lib;

import java.util.HashMap;
import java.util.Map;
import Libdiscount.*;

/**
 * คลาสสำหรับจัดการโปรโมชั่นของสินค้าแต่ละชิ้น
 */
public class PricingService {
    private final Map<String, DiscountStrategy> strategyMap;
    private final DiscountStrategy defaultStrategy;

    /**
     * สร้าง PricingService พร้อมกลยุทธ์เริ่มต้น
     */
    public PricingService() {
        this.strategyMap = new HashMap<>();
        this.defaultStrategy = new DefaultPricingStrategy();
    }

    /**
     * เพิ่มหรืออัปเดตโปรโมชั่นสำหรับสินค้า
     * @param sku รหัสสินค้า
     * @param strategy กลยุทธ์ส่วนลด
     */
    public void addStrategy(String sku, DiscountStrategy strategy) {
        strategyMap.put(sku, strategy);
    }

    /**
     * คำนวณราคาสินค้าในตะกร้า
     * @param item รายการสินค้า
     * @return ราคาหลังโปรโมชั่น
     */
    public double calculateItemPrice(CartItem item) {
        String sku = item.getProduct().getProductId();
        DiscountStrategy strategy = strategyMap.getOrDefault(sku, defaultStrategy);
        return strategy.calculatePrice(item);
    }
}
