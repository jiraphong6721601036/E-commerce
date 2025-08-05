package Lib;

import java.util.ArrayList;
import java.util.List;

/**
 * คลาสหลักสำหรับตะกร้าสินค้า
 */
public class ShoppingCart {
    private final List<CartItem> items;
    private final PricingService pricingService;
    private final ProductCatalog catalog;

    /**
     * สร้างตะกร้าสินค้าใหม่
     * @param pricingService ตัวจัดการโปรโมชั่น
     * @param catalog แคตตาล็อกสินค้า
     */
    public ShoppingCart(PricingService pricingService, ProductCatalog catalog) {
        this.pricingService = pricingService;
        this.catalog = catalog;
        this.items = new ArrayList<>();
    }

    /**
     * เพิ่มสินค้าเข้าตะกร้า
     * @param productId รหัสสินค้า
     * @param quantity จำนวน
     */
    public void addItem(String productId, int quantity) {
        if (productId == null || quantity <= 0) 
        return;
        Product product = catalog.findById(productId);
        if (product == null) 
        return;

        for (CartItem item : items) {
            if (item.getProduct().equals(product)) {
                item.increaseQuantity(quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    /**
     * ลบสินค้าจากตะกร้า
     * @param productId รหัสสินค้า
     */
    public void removeItem(String productId) {
        Product p = catalog.findById(productId);
        if (p == null) return;
        items.removeIf(item -> item.getProduct().equals(p));
    }

    /**
     * ล้างตะกร้าทั้งหมด
     */
    public void clearCart() {
        items.clear();
    }

    /**
     * คำนวณราคารวมของตะกร้า
     * @return ราคารวมทั้งหมดหลังหักส่วนลด
     */
    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += pricingService.calculateItemPrice(item);
        }
        return total;
    }

    /**
     * คืนจำนวนรายการในตะกร้า
     * @return จำนวน CartItem
     */
    public int getItemCount() {
        return items.size();
    }
}
