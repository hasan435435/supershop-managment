
package SupershopManagementSystem;

import java.util.Scanner;

public class Admin extends Person {

    private final String username = "tarek";
    private final String password = "1234";

    public Admin(String name) {
        super(name);
    }

    
    public void displayRole() {
        System.out.println("I am an Admin.");
    }

    
    public boolean login(String username, String password) {

        if (this.username.equals(username) &&
            this.password.equals(password)) {

            System.out.println("Login successful!");
            return true;

        } else {
            System.out.println("Invalid username or password!");
            return false;
        }
    }

    
    public void adminPanel(Scanner sc) {

        int choice;

        do {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Remove Product");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    removeProduct(sc);
                    break;

                case 4:
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    
    private void addProduct(Scanner sc) {

        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        System.out.print("Enter product quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        if (name.trim().isEmpty() || price <= 0 || quantity <= 0) {
            System.out.println("Invalid product information!");
            return;
        }

        Product product = new Product(
            ShopData.nextProductId++,
            name,
            price,
            quantity
        );

        ShopData.products.add(product);

        System.out.println("Product added successfully!");
    }

    
    private void viewProducts() {

        System.out.println("\n===== PRODUCT LIST =====");

        if (ShopData.products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : ShopData.products) {
            product.displayProduct();
        }
    }

    
    private void removeProduct(Scanner sc) {

        viewProducts();

        if (ShopData.products.isEmpty()) {
            return;
        }

        System.out.print("Enter product ID to remove: ");
        int id = sc.nextInt();
        sc.nextLine();

        Product productToRemove = null;

        for (Product product : ShopData.products) {

            if (product.getId() == id) {
                productToRemove = product;
                break;
            }
        }

        if (productToRemove == null) {
            System.out.println("Product not found!");
            return;
        }

        
        for (int i = 0; i < ShopData.cart.size(); i++) {

            if (ShopData.cart.get(i).getProduct().getId() == id) {
                ShopData.cart.remove(i);
                i--;
            }
        }

        ShopData.products.remove(productToRemove);

        System.out.println("Product removed successfully!");
    }
}
