package model;
import java.util.ArrayList;

public class Order{
    private int orderId;
    private String customerName;
    private ArrayList<OrderItem> items;
    private String status;

    public Order(int  orderId, String customerName){
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.status = "NEW";
    }

    public void setOrderId(int orderId){ this.orderId = orderId; }
    public int getOrderId(){ return this.orderId; }

    public void setCustomerName(String customerName){ this.customerName = customerName; }
    public String getCustomerName(){ return this.customerName; }

    public ArrayList<OrderItem> getItems(){
        return new ArrayList<>(items);
    }
    public void setItems(ArrayList<OrderItem> items){
        if(items == null){
            this.items = new ArrayList<>();
        } else {
            this.items = new ArrayList<>(items);
        }
    }

    public void setStatus(String status){ this.status = status; }
    public String getStatus(){ return this.status; }

    public void addItem(OrderItem item){
        if(item == null || !item.getAvailable()) return;
        items.add(item);
    }

    public boolean removeItemById(String itemId){
        if(itemId == null) return false;
        for(int i = 0; i < items.size(); i++){
            OrderItem current = items.get(i);
            if(current.getItemId() != null && current.getItemId().equalsIgnoreCase(itemId)){
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public double calculateTotal() {
        double sum = 0.0;
        for (OrderItem item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    @Override
    public String toString(){
        return "Order " + orderId + " | Customer: " + customerName + " | Status: "
                + status + " | Total: " + String.format("%.2f", calculateTotal())
                + "\nItems:\n" + getItems().toString();
    }
}