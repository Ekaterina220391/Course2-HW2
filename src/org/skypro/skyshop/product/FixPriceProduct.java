package org.skypro.skyshop.product;


 class FixedPriceProduct extends Product {
    private final int price;

    public FixedPriceProduct(String name, int price) {
        super(name);
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String toString() {
        return "Абонемент: Фиксированная цена " + price;
    }
}