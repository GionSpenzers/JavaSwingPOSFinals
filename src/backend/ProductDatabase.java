package backend;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    public static List<Product> getCakes() {
        List<Product> cakes = new ArrayList();
        cakes.add(new Product("A01", "Cake", "Mango Bravo", 1900, "asset/productImage/A01-cake_mangobravo.png"));
        cakes.add(new Product("A02", "Cake", "Brazo De Mercedes", 1100, "asset/productImage/A02-cake_brazoDeMercedez.png"));
        cakes.add(new Product("A03", "Cake", "Pistachio", 1200, "asset/productImage/A03-cake_pistachio.png"));
        return cakes;
    }

    public static List<Product> getDonuts() {
        List<Product> donuts = new ArrayList();
        donuts.add(new Product("B01", "Donut", "Glaze", 30, "asset/productImage/B01-donut_glaze.png"));
        donuts.add(new Product("B02", "Donut", "Chocolate", 35, "asset/productImage/B02-donut_chocolate.png"));
        donuts.add(new Product("B03", "Donut", "Bavarian", 30, "asset/productImage/B03-donut_bavarian.png"));
        return donuts;
    }

    public static List<Product> getIceCream() {
        List<Product> iceCream = new ArrayList();
        iceCream.add(new Product("C01", "Ice Cream", "Cookies & Cream", 120, "asset/productImage/C01-icecream_cookies.png"));
        iceCream.add(new Product("C02", "Ice Cream", "Mango Graham", 110, "asset/productImage/C02-icecream_mangoGraham.png"));
        iceCream.add(new Product("C03", "Ice Cream", "Ube", 120, "asset/productImage/C03-icecream_ube.png"));
        return iceCream;
    }
}
