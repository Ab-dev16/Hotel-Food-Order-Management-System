package CS.COM;

class FoodItem {
    private int id;
    private String name;
    private double price;

public FoodItem(int id, String name, double price) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Food ID must be greater than zero.");
        }

 this.id = id;
        setName(name);
        setPrice(price);
    }

     public int getId() {
        return id;
    }
    
 public String getName() {
        return name;
    }
   
public double getPrice() {
        return price;
    }

 public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Food name cannot be empty.");
        }
 
  this.name = name.trim();
    }

 public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                    "Food price must be a valid positive number.");
        }

        this.price = price;
    }

    @Override
    public String toString() {
        return id + " - " + name + " ($" + price + ")";
    }
}


   
