
package CS.COM;
import java.util.*;

class Order {
    private int id;
    private Customer customer;
    private List<OrderItem> items;

    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    public int getId() { return id; }
    public Customer getCustomer() { return customer; }

    public void addItem(FoodItem item, int qty) {
        items.add(new OrderItem(item, qty));
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public String toString() {
        return "Order ID: " + id +
                ", Customer: " + customer.getName() +
                ", Total: $" + calculateTotal();
    }
}