
package SupershopManagementSystem;

import java.util.ArrayList;

public class ShopData {


    public static ArrayList<Product> products = new ArrayList<>();

    
    public static ArrayList<CartItem> cart = new ArrayList<>();

    
    public static int nextProductId = 1;


    public static void loadSampleProducts() {

        products.add(new Product(nextProductId++, "Rice", 70, 50));
        products.add(new Product(nextProductId++, "Sugar", 120, 30));
        products.add(new Product(nextProductId++, "Milk", 90, 20));
        products.add(new Product(nextProductId++, "Oil", 180, 25));
        products.add(new Product(nextProductId++, "Egg", 12, 100));
    }
}
