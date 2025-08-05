package Lib;

import java.util.ArrayList;
import java.util.List;

/**
 * คลาสสำหรับเก็บรายการสินค้าทั้งหมดในระบบ
 */
public class ProductCatalog {
    private final List<Product> products;

    /**
     * สร้างคลังสินค้าใหม่
     */
    public ProductCatalog() {
        this.products = new ArrayList<>();
    }

    /**
     * เพิ่มสินค้าเข้าแคตตาล็อก
     * @param product สินค้าที่จะเพิ่ม
     */
    public void addProduct(Product product) {
    if (findById(product.getProductId()) != null)
        throw new IllegalArgumentException("Duplicate product.");
    products.add(product);
}



    /**
     * ค้นหาสินค้าด้วย productId
     * @param productId รหัสสินค้า
     * @return สินค้า หรือ null หากไม่พบ
     */
    public Product findById(String productId) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) return p;
        }
        return null;
    }
}
