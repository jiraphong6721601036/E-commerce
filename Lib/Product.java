package Lib;

/**
 * คลาสที่ใช้แทนข้อมูลของสินค้า (Immutable)
 * เก็บ productId, productName และราคาของสินค้า
 */
public final class Product {
    private final String productId;
    private final String productName;
    private final double price;

    /**
     * สร้างสินค้าใหม่
     * @param productId รหัสสินค้า (ต้องไม่เป็น null หรือว่าง)
     * @param productName ชื่อสินค้า (ต้องไม่เป็น null หรือว่าง)
     * @param price ราคาสินค้า (ต้องไม่ติดลบ)
     */
    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        checkRep();
    }

    private void checkRep() {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("productId ต้องไม่ว่าง");
        if (productName == null || productName.isBlank()) throw new IllegalArgumentException("productName ต้องไม่ว่าง");
        if (price < 0) throw new IllegalArgumentException("price ต้องไม่ติดลบ");
    }

    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }

    /**
     * สินค้าสองชิ้นถือว่าเท่ากันหาก productId เหมือนกัน
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Product)) return false;
        Product other = (Product) o;
        return this.productId.equals(other.productId);
    }

    @Override
    public int hashCode() {
        return productId.hashCode();
    }
}
