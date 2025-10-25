package com.coffee.config;

import com.coffee.entity.Category;
import com.coffee.entity.Product;
import com.coffee.service.CategoryService;
import com.coffee.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CategoryService cateService;

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        // ===== Category 1: Trà sữa =====
        Category cat1 = new Category(
                "Trà sữa",
                "Các dòng trà sữa chuẩn vị, nguyên liệu kiểm soát chất lượng, topping phong phú."
        );
        Product ts01 = new Product("TS01", "Trà Sữa Truyền Thống Medium", 120, 42_000);
        Product ts02 = new Product("TS02", "Trà Sữa Trân Châu Đen",      120, 45_000);
        Product ts03 = new Product("TS03", "Hồng Trà Sữa",               100, 42_000);
        Product ts04 = new Product("TS04", "Matcha Latte",                90, 49_000);
        cat1.addProduct(ts01); cat1.addProduct(ts02); cat1.addProduct(ts03); cat1.addProduct(ts04);

        // ===== Category 2: Cà phê =====
        Category cat2 = new Category(
                "Cà phê",
                "Cà phê rang xay – pha phin và pha máy; đậm hương, cân bằng vị."
        );
        Product cf01 = new Product("CF01", "Cà Phê Đen Đá",            200, 29_000);
        Product cf02 = new Product("CF02", "Cà Phê Sữa Đá",            200, 35_000);
        Product cf03 = new Product("CF03", "Americano Nóng Đá",        150, 42_000);
        Product cf04 = new Product("CF04", "Cappuccino",               100, 52_000);
        Product cf05 = new Product("CF05", "Espresso Đôi",             100, 45_000);
        cat2.addProduct(cf01); cat2.addProduct(cf02); cat2.addProduct(cf03); cat2.addProduct(cf04); cat2.addProduct(cf05);

        // ===== Category 3: Giải khát =====
        Category cat3 = new Category(
                "Giải khát",
                "Nước có ga, nước tăng lực và đồ uống đóng chai, giải nhiệt tức thì."
        );
        Product nk01 = new Product("GK01", "Nước Tăng Lực Vị Chanh",   300, 25_000);
        Product nk02 = new Product("GK02", "Isotonic Thể Thao",        300, 23_000);
        Product nk03 = new Product("GK03", "Soda Việt Quất",           150, 32_000);
        cat3.addProduct(nk01); cat3.addProduct(nk02); cat3.addProduct(nk03);

        // ===== Category 4: Bánh & đồ ngọt =====
        Category cat4 = new Category(
                "Bánh và đồ ngọt",
                "Bánh nướng và bánh lạnh tươi mỗi ngày, dùng kèm đồ uống."
        );
        Product bk01 = new Product("BK01", "Croissant Bơ",              60, 28_000);
        Product bk02 = new Product("BK02", "Bánh Su Kem",               70, 22_000);
        Product bk03 = new Product("BK03", "Bánh Tiramisu Lát",         40, 42_000);
        cat4.addProduct(bk01); cat4.addProduct(bk02); cat4.addProduct(bk03);

        // ===== Category 5: Sinh tố & đá xay =====
        Category cat5 = new Category(
                "Sinh tố và đá xay",
                "Sinh tố trái cây tươi và các dòng đá xay đặc trưng."
        );
        Product sm01 = new Product("ST01", "Sinh Tố Xoài",              90, 49_000);
        Product sm02 = new Product("ST02", "Sinh Tố Dâu Tây",           90, 52_000);
        Product sm03 = new Product("ST03", "Cookie Đá Xay",             80, 59_000);
        cat5.addProduct(sm01); cat5.addProduct(sm02); cat5.addProduct(sm03);

        // Lưu dữ liệu
        cateService.saveCategory(cat1);
        cateService.saveCategory(cat2);
        cateService.saveCategory(cat3);
        cateService.saveCategory(cat4);
        cateService.saveCategory(cat5);

    }
}
