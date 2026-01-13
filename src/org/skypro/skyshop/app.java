package org.skypro.skyshop;

import org.skypro.skyshop.product.product;

public class app {
    public static void main(String[] args) {
        product product = new product("Телефон", 50000);

        System.out.println(product.getName());
        System.out.println(product.getPrice());
    }
}