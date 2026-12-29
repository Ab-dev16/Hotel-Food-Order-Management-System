
package CS.COM;
import java.util.*;

public class HotelSystem {
    static Scanner sc = new Scanner(System.in);
    static MenuService menuService = new MenuService();
    static OrderService orderService = new OrderService();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== HOTEL FOOD ORDER SYSTEM =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. View Menu");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. Delete Food Item");
            System.out.println("6. Delete Order");
            System.out.println("7. Search Food");
            System.out.println("8. Search Order");
            System.out.println("9. Update Food");
            System.out.println("10. Update Order");
            System.out.println("11. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addFood(); break;
                case 2: menuService.viewMenu(); break;
                case 3: placeOrder(); break;
                case 4: orderService.viewOrders(); break;
                case 5: deleteFood(); break;
                case 6: deleteOrder(); break;
                case 7: searchFood(); break;
                case 8: searchOrder(); break;
                case 9: updateFood(); break;
                case 10: updateOrder(); break;
                case 11: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 11);
    }

    // ---------- 1 ----------
    static void addFood() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        menuService.addFood(new FoodItem(id, name, price));
    }

    // ---------- 3 ----------
    static void placeOrder() {
        System.out.print("Customer ID: ");
        int cid = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String cname = sc.nextLine();

        Customer customer = new Customer(cid, cname);

        System.out.print("Order ID: ");
        int oid = sc.nextInt();

        Order order = new Order(oid, customer);

        while (true) {
            System.out.print("Food ID (0 stop): ");
            int fid = sc.nextInt();

            if (fid == 0) break;

            FoodItem item = menuService.findFood(fid);

            if (item != null) {
                System.out.print("Quantity: ");
                int qty = sc.nextInt();
                order.addItem(item, qty);
            } else {
                System.out.println("Item not found!");
            }
        }

        orderService.placeOrder(order);
        System.out.println("Order placed!");
    }

    // ---------- 5 ----------
    static void deleteFood() {
        System.out.print("Food ID: ");
        int id = sc.nextInt();
        menuService.deleteFood(id);
    }

    // ---------- 6 ----------
    static void deleteOrder() {
        System.out.print("Order ID: ");
        int id = sc.nextInt();
        orderService.deleteOrder(id);
    }

    // ---------- 7 ----------
    static void searchFood() {
        System.out.print("Food ID: ");
        int id = sc.nextInt();

        FoodItem item = menuService.findFood(id);
        if (item != null) System.out.println(item);
        else System.out.println("Not found!");
    }

    // ---------- 8 ----------
    static void searchOrder() {
        System.out.print("Order ID: ");
        int id = sc.nextInt();

        Order order = orderService.findOrder(id);
        if (order != null) System.out.println(order);
        else System.out.println("Not found!");
    }

    static void updateFood() {
        System.out.print("Food ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New Name: ");
        String name = sc.nextLine();

        System.out.print("New Price: ");
        double price = sc.nextDouble();

        menuService.updateFood(id, name, price);
    }

    // ---------- 10 ----------
    static void updateOrder() {
        System.out.print("Order ID: ");
        int oid = sc.nextInt();

        Order order = orderService.findOrder(oid);

        if (order == null) {
            System.out.println("Order not found!");
            return;
        }

        System.out.print("Food ID to add: ");
        int fid = sc.nextInt();

        FoodItem item = menuService.findFood(fid);

        if (item != null) {
            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            order.addItem(item, qty);
            System.out.println("Order updated!");
        } else {
            System.out.println("Food not found!");
        }
    }
}