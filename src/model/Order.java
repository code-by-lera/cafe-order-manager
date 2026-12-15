package model;
import java.util.ArrayList;

public class Order{
    private int orderId;
    private String customerName;
    private ArrayList<OrderItem> items;
    private String status;

    public Order(int  orderId, String customerName){
        setOrderId(orderId);
        setCustomerName(customerName);
        this.items = new ArrayList<>();
        this.status = "NEW";
    }

    public void setOrderId(int orderId){
        if(orderId <= 0){
            throw new IllegalArgumentException("Order Id must be a positive number");
        }
        this.orderId = orderId;
    }
    public int getOrderId(){ return this.orderId; }

    public void setCustomerName(String customerName){
        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Customer Name cannot be null or blank");
        }
        this.customerName = customerName.trim();
    }
    public String getCustomerName(){ return this.customerName; }

    public ArrayList<OrderItem> getItems(){
        return new ArrayList<>(items);
    }
    public void setItems(ArrayList<OrderItem> items){
        if(items == null){
            this.items = new ArrayList<>();
            return;
        }
        ArrayList<OrderItem> copy = new ArrayList<>();
        for(OrderItem item : items){
            if(item == null){
                throw new IllegalArgumentException("Order items list cannot contain null");
            }
            copy.add(item);
        }
        this.items = copy;
    }

    public void setStatus(String status){
        if(status == null){
            throw new IllegalArgumentException("Status cannot be null");
        }
        String normalized = status.trim().toUpperCase();
        if(!normalized.equals("NEW") &&
                !normalized.equals("PREPARING") &&
                !normalized.equals("PREPARED")){
            throw new IllegalArgumentException("Status can be only 'NEW', 'PREPARING' or 'PREPARED'");
        }
        this.status = normalized;
    }
    public String getStatus(){ return this.status; }


    public void addItem(OrderItem newItem){
        if("PREPARED".equals(this.status)){
            throw new IllegalStateException("Cannot add items to a PREPARED order");
        }
        if(newItem == null){
            throw new IllegalArgumentException("Item cannot be null");
        }
        if(!newItem.isAvailable()){
            throw new IllegalArgumentException("Item is not available");
        }
        items.add(newItem);
    }

    public void removeItemById(String idToRemove){
        if("PREPARED".equals(this.status)){
            throw new IllegalStateException("Cannot remove items from a PREPARED order");
        }
        if(idToRemove == null || idToRemove.isBlank()){
            throw new IllegalArgumentException("Introduce a valid Id to remove");
        }
        for(int i = items.size() - 1; i >= 0; i--){
            if(idToRemove.trim().equalsIgnoreCase(items.get(i).getItemId())){
                items.remove(i);
            }
        }
    }

    public boolean hasItemById(String itemId){
        if(itemId == null || itemId.isBlank()){
            throw new IllegalArgumentException("ItemId can't be null or blank");
        }
        String target = itemId.trim();
        for(OrderItem item : items){
            if(item.getItemId().equalsIgnoreCase(target)){
                return true;
            }
        }
        return false;
    }

    //how many times a specific item appears in order
    public int countItemById(String itemId){
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("ItemId cannot be null or blank");
        }
        String target = itemId.trim();
        int count = 0;
        for(OrderItem item : items){
            if(item.getItemId().equalsIgnoreCase(target)) {
                count++;
            }
        }
        return count;
    }

    public void clearItems(){
        if("PREPARED".equalsIgnoreCase(this.status)){
            throw new IllegalArgumentException("You cannot clear a prepared order!");
        }
        items.clear();
    }

    public boolean advanceStatus(){
        if("NEW".equalsIgnoreCase(this.status)){
            this.status = "PREPARING";
            return true;
        }
        if("PREPARING".equalsIgnoreCase(this.status)){
            this.status = "PREPARED";
            return true;
        }
        if("PREPARED".equalsIgnoreCase(this.status)){
            throw new IllegalStateException("The order is already in its final status!");
        }
        return false;
    }

    public double calculateTotal(){
        double total = 0.0;
        for(OrderItem item : items){
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Order ").append(orderId).append(" | Customer: ").append(customerName)
                .append(" | Status: ").append(status).append(" | Total: ").append(calculateTotal())
                .append("\nItems:");

        ArrayList<OrderItem> currentItems = getItems();
        if(currentItems.isEmpty()){
            sb.append("\n (none)");
        } else {
            for(OrderItem item : currentItems){
                sb.append("\n ").append(item);
            }
        }
        return sb.toString();
    }
}