package org.skypro.skyshop.product;
import java.util.*;

public class ProductBasket {
    Map<String, List<Product>> basketByName = new HashMap<>();

    public int getTotalPrice() {
        int total = 0;
        for (List<Product> nameList : basketByName.values()) {
            for (Product p : nameList) {
                total += p.getPrice();
            }
        }
        return total;
    }


    public void print() {
        boolean hasProducts = false;
        int specialCount = 0;

        for (List<Product> nameList : basketByName.values()) {
            for (Product p : nameList) {
                System.out.println(p.toString());
                if (p.isSpecial()) {
                    specialCount++;
                }
                hasProducts = true;
            }
        }

        if (!hasProducts) {
            System.out.println("в корзине пусто");
        } else {
            System.out.println("Итого: " + getTotalPrice());
            System.out.println("Специальных товаров: " + specialCount);
        }
    }

    public boolean contains(String name) {
        return basketByName.containsKey(name);
    }


    public void clear() {

        basketByName.clear();
        ;
    }

    public List<Product> removeByName(String name) {
        List<Product> removed = basketByName.remove(name);
        return removed != null ? removed : new ArrayList<>();
    }

    public void addProduct(Product product) {

        String name = product.getName();
        List<Product> nameList = basketByName.get(name);
        if (nameList == null) {
            nameList = new ArrayList<>();
            basketByName.put(name, nameList);
        }
        nameList.add(product);  // ← ВСЁ!
    }
}
