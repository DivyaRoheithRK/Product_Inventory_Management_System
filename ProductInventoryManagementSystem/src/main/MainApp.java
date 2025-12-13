package main;

import dao.ProductDAO;
import model.Product;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Quantity");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine();
                System.out.print("Product Name: ");
                String name = sc.nextLine();

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                System.out.print("Price: ");
                double price = sc.nextDouble();

                dao.addProduct(new Product(name, qty, price));
            }
            else if (choice == 2) {
                dao.viewProducts();
            }
            else if (choice == 3) {
                System.out.print("Product ID: ");
                int id = sc.nextInt();

                System.out.print("New Quantity: ");
                int qty = sc.nextInt();

                dao.updateQuantity(id, qty);
            }
            else {
                break;
            }
        }
        sc.close();
    }
}
