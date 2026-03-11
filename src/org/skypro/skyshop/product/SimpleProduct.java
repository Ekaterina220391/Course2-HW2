package org.skypro.skyshop.product;


 class SimpleProduct extends Product {
    private final int price;

    public SimpleProduct(String name, int price) {
        super(name);  // ← Вызываем конструктор родителя!
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public String toString() {
        return getName() + ": " + price;
    }
}