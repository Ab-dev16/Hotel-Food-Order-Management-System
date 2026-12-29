
package CS.COM;
import java.util.*;

class MenuService {
    private List<FoodItem> menu = new ArrayList<>();

    public void addFood(FoodItem item) {
        menu.add(item);
    }

    public void viewMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu is empty!");
            return;
        }
        for (FoodItem item : menu) {
            System.out.println(item);
        }
    }

    public FoodItem findFood(int id) {
        for (FoodItem item : menu) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public void deleteFood(int id) {
        menu.removeIf(item -> item.getId() == id);
    }

    public void updateFood(int id, String name, double price) {
        FoodItem item = findFood(id);
        if (item != null) {
            item.setName(name);
            item.setPrice(price);
            System.out.println("Food updated!");
        } else {
            System.out.println("Food not found!");
        }
    }
}