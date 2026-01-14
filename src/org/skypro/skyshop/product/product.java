package org.skypro.skyshop.product;

public class product {

    private final String name;
    private final int price;

    public product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}