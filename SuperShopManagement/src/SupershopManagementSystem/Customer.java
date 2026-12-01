
package SupershopManagementSystem;

import java.util.Scanner;

public class Customer extends Person {

    public Customer(String name) {
        super(name);
    }

    
    public void displayRole() {
        System.out.println("I am a Customer.");
    }

    // Customer menu
    public void customerPanel(Scanner sc) {

        int choice = 0;

        do {
            System.out.println("\n===== CUSTOMER PANEL =====");
            System.out.println("Welcome, " + name);
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        viewProducts();
                        break;

                    case 2:
                        addToCart(sc);
                        break;

                    case 3:
                        removeFromCart(sc);
                        break;

                    case 4:
                        viewCart();
                        break;

                    case 5:
                        checkout();
                        break;

                    case 6:
                        System.out.println("Returning to main menu...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }

        } while (choice != 6);
    }


    private void viewProducts() {

        System.out.println("\n===== AVAILABLE PRODUCTS =====");

        if (ShopData.products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : ShopData.products) {
            product.displayProduct();
        }
    }


    private void addToCart(Scanner sc) {

        viewProducts();

        if (ShopData.products.isEmpty()) {
            return;
        }

        try {
            System.out.print("Enter product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero!");
                return;
            }

            Product selectedProduct = null;

            for (Product product : ShopData.products) {

                if (product.getId() == id) {
                    selectedProduct = product;
                    break;
                }
            }

            if (selectedProduct == null) {
                System.out.println("Product not found!");
                return;
            }

            if (quantity > selectedProduct.getQuantity()) {
                System.out.println("Not enough stock available!");
                return;
            }

            
            for (CartItem item : ShopData.cart) {

                if (item.getProduct().getId() == id) {

                    int newQuantity = item.getQuantity() + quantity;

                    if (newQuantity > selectedProduct.getQuantity()) {
                        System.out.println("Not enough stock available!");
                        return;
                    }

                    item.setQuantity(newQuantity);

                    System.out.println("Cart updated successfully!");
                    return;
                }
            }

            CartItem newItem = new CartItem(selectedProduct, quantity);

            ShopData.cart.add(newItem);

            System.out.println("Product added to cart successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.nextLine();
        }
    }


    private void removeFromCart(Scanner sc) {

        viewCart();

        if (ShopData.cart.isEmpty()) {
            return;
        }

        try {
            System.out.print("Enter product ID to remove: ");
            int id = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < ShopData.cart.size(); i++) {

                if (ShopData.cart.get(i).getProduct().getId() == id) {

                    ShopData.cart.remove(i);

                    System.out.println("Product removed from cart!");
                    return;
                }
            }

            System.out.println("Product not found in cart!");

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
            sc.nextLine();
        }
    }

    
    private void viewCart() {

        System.out.println("\n===== YOUR SHOPPING CART =====");

        if (ShopData.cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        double grandTotal = 0;

        for (CartItem item : ShopData.cart) {

            item.displayCartItem();

            grandTotal += item.getTotalPrice();
        }

        System.out.println("----------------------------");
        System.out.println("Grand Total: " + grandTotal + " BDT");
    }

    
    private void checkout() {

        if (ShopData.cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        
        for (CartItem item : ShopData.cart) {

            if (item.getQuantity() > item.getProduct().getQuantity()) {
                System.out.println(
                    "Not enough stock for " + item.getProduct().getName()
                );
                return;
            }
        }

        viewCart();

        System.out.println("\nCheckout successful!");
        System.out.println("Thank you for shopping, " + name + "!");

        
        for (CartItem item : ShopData.cart) {

            Product product = item.getProduct();

            product.setQuantity(
                product.getQuantity() - item.getQuantity()
            );
        }

        
        ShopData.cart.clear();
    }
}
