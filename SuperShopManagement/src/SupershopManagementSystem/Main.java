
package SupershopManagementSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        ShopData.loadSampleProducts();

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println("     SUPER SHOP MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        adminMenu(sc);
                        break;

                    case 2:
                        customerMenu(sc);
                        break;

                    case 3:
                        System.out.println("Thank you for using our system!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (Exception e) {

                System.out.println("Invalid input! Please enter a number.");

                sc.nextLine();
            }

        } while (choice != 3);

        sc.close();
    }

    
    public static void adminMenu(Scanner sc) {

        Admin admin = new Admin("Shop Admin");

        System.out.println("\n===== ADMIN LOGIN =====");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (admin.login(username, password)) {
            admin.displayRole();
            admin.adminPanel(sc);
        }
    }

    
    public static void customerMenu(Scanner sc) {

        System.out.println("\n===== CUSTOMER ENTRY =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        Customer customer = new Customer(name);

        customer.displayRole();
        customer.customerPanel(sc);
    }
}
