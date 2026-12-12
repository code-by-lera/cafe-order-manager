package model;
public class OrderItem{
    private String itemId;
    private String name;
    private double price;
    private String category;
    private boolean available;

    public OrderItem(String itemId, String name, double price, String category, boolean available){
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.category = category;
        this.available = available;
    }

    public String getItemId(){
        return itemId;
    }
    public void setItemId(String itemId){
        this.itemId = itemId;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getPrice(){
        return this.price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public String getCategory(){
        return this.category;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public boolean getAvailable(){
        return this.available;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }





    @Override
    public String toString(){
        return itemId + " | " + name + " | " +  price + "MDL | Category: " + category + " | Available: " + available;
    }
} 