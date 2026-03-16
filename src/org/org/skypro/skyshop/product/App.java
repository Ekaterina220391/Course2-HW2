package org.skypro.skyshop.product;
import org.skypro.skyshop.product.ProductBasket;
import java.util.List;
 import org.skypro.skyshop.product.SimpleProduct;
 import org.skypro.skyshop.product.DiscountProduct;
import org.skypro.skyshop.product.FixedPriceProduct;
public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();


        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new DiscountProduct("Молоко", 100, 20));
        basket.addProduct(new FixedPriceProduct("Абонемент", 150));

        basket.print();

        // ✅ ТЕСТ removeByName()
        System.out.println("\n=== УДАЛЕНИЕ МОЛОКА ===");
        List<Product> removed = basket.removeByName("Молоко");
        System.out.println("Удалено: " + removed.size());  // ← System.out!

        for (Product p : removed) {
            System.out.println("Удалён: " + p);
        }

        basket.print();

        // Тест пустого
        System.out.println("\n=== НЕСУЩЕСТВУЮЩИЙ ===");
        List<Product> empty = basket.removeByName("Яблоко");
        System.out.println("Пустой список: " + empty.isEmpty());
    }
}