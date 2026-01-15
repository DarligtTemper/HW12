package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {
        Product phone = new Product("Телефон", 50_000);
        Product laptop = new Product("Ноутбук", 120_000);
        Product mouse = new Product("Мышь", 2_000);
        Product keyboard = new Product("Клавиатура", 5_000);
        Product monitor = new Product("Монитор", 30_000);
        Product tablet = new Product("Планшет", 40_000);

        ProductBasket basket = new ProductBasket();

        System.out.println("Добавление прдуктов: ");
        basket.addProduct(phone);
        basket.addProduct(laptop);
        basket.addProduct(mouse);
        basket.addProduct(keyboard);
        basket.addProduct(monitor);


        System.out.println("Добавление в заполненную корзину: ");
        basket.addProduct(phone);

        System.out.println("Печать содержимого корзины: ");
        basket.printBasket();

        System.out.println("Стоимость корзины");
        System.out.println("Итого: " + basket.getTotalPrice());

        System.out.println("Поиск товара:");
        System.out.println("Есть телефон" + basket.containsProduct("Телефон"));

        System.out.println("Поиск отсутсвующего товара: ");
        System.out.println("Есть камера: " + basket.containsProduct("Камера"));

        System.out.println("Очистка корзины");
        basket.clear();

        System.out.println("Печать пустой коризны:");
        basket.clear();

        System.out.println("Стоимость пустой корзины: ");
        System.out.println("Итого: " + basket.getTotalPrice());

        System.out.println("Поиск в пустой корзине: ");
        System.out.println("есть телефон " + basket.containsProduct("Телефон"));

    }
}