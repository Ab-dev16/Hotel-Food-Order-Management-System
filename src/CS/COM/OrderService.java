
package CS.COM;
import java.util.*;

class OrderService {
    private List<Order> orders = new ArrayList<>();

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders!");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    public Order findOrder(int id) {
        for (Order o : orders) {
            if (o.getId() == id) return o;
        }
        return null;
    }

    public void deleteOrder(int id) {
        orders.removeIf(o -> o.getId() == id);
    }
}