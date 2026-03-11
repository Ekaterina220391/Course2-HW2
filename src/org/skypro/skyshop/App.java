package org.skypro.skyshop;

import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.ProductBasket;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
    ProductBasket basket = new ProductBasket();

    try {
        basket.add(new SimpleProduct("Хлеб", 50));
        basket.add(new DiscountedProduct("Молоко", 100, 20));
        basket.add(new FixPriceProduct("Абонемент"));
        System.out.println("✅ Корректные товары добавлены");
    } catch (IllegalArgumentException e) {
        System.out.println("Ошибка: " + e.getMessage());
    }

    basket.print();

    System.out.println("\n=== ТЕСТЫ ИСКЛЮЧЕНИЙ ===");

    testProductException("Пустое имя", () -> new SimpleProduct("", 30));
    testProductException("Null имя", () -> new SimpleProduct(null, 30));
    testProductException("Отрицательная цена SimpleProduct", () -> new SimpleProduct("Яблоки", -10));
    testProductException("Скидка > 100%", () -> new DiscountedProduct("Сыр", 200, 150));
    testProductException("Отрицательная скидка", () -> new DiscountedProduct("Масло", 80, -5));

    basket.clear();
}

public static void testProductException(String testName, Runnable code) {
    try {
        code.run();  // Попытка создания → исключение!
        System.out.println("❌ Тест '" + testName + "' НЕ сработал!");
    } catch (IllegalArgumentException e) {
        System.out.println("✅ '" + testName + "': " + e.getMessage());
    }
}
}

