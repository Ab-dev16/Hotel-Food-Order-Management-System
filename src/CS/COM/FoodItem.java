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


    
    

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) {
        if (name != null && !name.isEmpty())
            this.name = name;
    }

    public void setPrice(double price) {
        if (price > 0) this.price = price;
    }

    public String toString() {
        return id + " - " + name + " ($" + price + ")";
    }
}
