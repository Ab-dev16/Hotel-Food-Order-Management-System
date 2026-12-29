package CS.COM;

class FoodItem {
    private int id;
    private String name;
    private double price;



    
    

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
