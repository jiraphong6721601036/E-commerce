package Lib;

/**
 * คลาสสำหรับเก็บรายการสินค้าในตะกร้า (Mutable)
 * ประกอบด้วยสินค้าและจำนวน
 */
public class CartItem {
    private final Product product;
    private int quantity;

    /**
     * สร้างรายการสินค้าใหม่
     * @param product สินค้า (ต้องไม่เป็น null)
     * @param quantity จำนวน (ต้องมากกว่า 0)
     */
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        checkRep();
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    /**
     * เพิ่มจำนวนสินค้า
     * @param amount จำนวนที่ต้องการเพิ่ม (ต้องมากกว่า 0)
     */
    public void increaseQuantity(int amount) {
        this.quantity += amount;
        checkRep();
    }

    private void checkRep() {
        if (product == null) throw new IllegalArgumentException("product ต้องไม่เป็น null");
        if (quantity <= 0) throw new IllegalArgumentException("quantity ต้องมากกว่า 0");
    }
}
