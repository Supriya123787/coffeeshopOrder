package coffeeshopOrder.main;

import java.util.Scanner;

import coffeeshopOrder.dao.ProductDAO;
import coffeeshopOrder.entity.Product;
import coffeeshopOrder.service.OrderService;

public class MainApp {

    public static void main(String[] args) {
        System.out.println("COFFEE SHOP APPLICATION STARTED");

        Scanner sc = new Scanner(System.in);
        ProductDAO pdao = new ProductDAO();
        OrderService os = new OrderService();

        try {
            while (true) {

                System.out.println("\n1.Add Product 2.Get Product 3.Update 4.Delete 5.Order 6.Exit");
                System.out.print("Enter choice: ");

                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    Product p = new Product();

                    System.out.print("Name: ");
                    p.setName(sc.nextLine());

                    System.out.print("Price: ");
                    p.setPrice(sc.nextDouble());

                    pdao.save(p);
                }

                else if (ch == 2) {
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    Product p = pdao.getById(id);

                    if (p != null) {
                        System.out.println(p.getName() + " ₹" + p.getPrice());
                    } else {
                        System.out.println("Product not found");
                    }
                }

                else if (ch == 3) {
                    Product p = new Product();

                    System.out.print("ID: ");
                    p.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("New Name: ");
                    p.setName(sc.nextLine());

                    System.out.print("New Price: ");
                    p.setPrice(sc.nextDouble());

                    pdao.update(p);
                }

                else if (ch == 4) {
                    System.out.print("ID: ");
                    pdao.delete(sc.nextInt());
                }

                else if (ch == 5) {
                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    os.placeOrder(pid, qty);
                }

                else if (ch == 6) {
                    System.out.println("Thank you!");
                    break;
                }

                else {
                    System.out.println("Invalid choice");
                }
            }

        } finally {
            sc.close();
        }
    }
}