package model;
public class OrderItem{
    private String itemId;
    private String name;
    private double price;
    private String category;
    private boolean available;

    public OrderItem(String itemId, String name, double price, String category, boolean available){
        setItemId(itemId); //instead of this.itemId = itemId;
        setName(name);
        setPrice(price);
        setCategory(category);
        setAvailable(available);
    }

    public String getItemId(){
        return itemId;
    }
    public void setItemId(String itemId){
        if(itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Id cannot be null or blank");
        }
        this.itemId = itemId.trim();
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
            this.name = name.trim();
    }
    public double getPrice(){
        return this.price;
    }
    public void setPrice(double price){
        if(price < 0.0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
    public String getCategory(){
        return this.category;
    }
    public void setCategory(String category){
        if(category == null || category.isBlank()){
            throw new IllegalArgumentException("Category cannot be null or blank");
        }
        this.category = category.trim();
    }
    public boolean isAvailable(){
        return this.available;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(itemId).append(" | ").append(name).append(" | ")
                .append(price).append("MDL | Category: ").append(category)
                .append(" | Available: ").append(available ? "Yes" : "No");
        return sb.toString();
    }
}