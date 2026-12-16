package service;
import model.OrderItem;
import model.Order;
import model.OrderStatus;

import java.util.ArrayList;

public class CafeManager {
    private ArrayList<OrderItem> menu;
    private ArrayList<Order> orders;

    public CafeManager(){
        this.menu = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    public OrderItem findItemById(String idToFind){
        if(idToFind == null || idToFind.isBlank()){
            return null;
        }
        String targetId = idToFind.trim();
        for(OrderItem item : menu){
            if(targetId.equals(item.getItemId())){
                return item;
            }
        }
        return null;
    }

    public boolean addMenuItem(OrderItem newItem){
        if(newItem == null){
            throw new IllegalArgumentException("Menu item cannot be null!");
        }
        if(findItemById(newItem.getItemId()) != null){
            return false;
        }
        menu.add(newItem);
        return true;
    }

    public ArrayList<OrderItem> getMenuItemsByCategory(String category){
        ArrayList<OrderItem> copy = new ArrayList<>();
        if(category == null || category.isBlank()){
            return copy;
        }
        String targetCategory = category.trim();
        for(OrderItem item : menu){
            if(targetCategory.equalsIgnoreCase(item.getCategory())){
                copy.add(item);
            }
        }
        return copy;
    }

    public boolean setItemAvailability(String itemId, boolean available){
        if(itemId == null || itemId.isBlank()){
            throw new IllegalArgumentException("ItemId cannot be null or blank!");
        }
        OrderItem target = findItemById(itemId);
        if(target == null){
            return false;
        }
        target.setAvailable(available);
        return true;
    }

    public Order findOrderById(int orderId){
        if(orderId <= 0){
            throw new IllegalArgumentException("Order id must be positive!");
        }
        for(Order order : orders){
            if(orderId == order.getOrderId()){
                return order;
            }
        }
        return null;
    }

    public boolean createOrder(int orderId, String customerName){
        if(orderId <= 0 || customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("You must provide valid data!");
        }
        if(findOrderById(orderId) != null){
            return false;
        }
        orders.add(new Order(orderId, customerName));
        return true;
    }

    public boolean addItemToOrder(int orderId, String itemId){
        if(orderId <= 0 || itemId == null || itemId.isBlank()){
            throw new IllegalArgumentException("You must provide valid data!");
        }
        Order order = findOrderById(orderId);
        if(order == null){
            return false;
        }
        OrderItem item = findItemById(itemId);
        if(item == null){
            return false;
        }
        order.addItem(item);
        return true;
    }

    public boolean removeItemFromOrder(int orderId, String itemId){
        if(orderId <= 0 || itemId == null || itemId.isBlank()){
            throw new IllegalArgumentException("You must provide valid data!");
        }
        Order order = findOrderById(orderId);
        if(order == null || !order.hasItemById(itemId)){
            return false;
        }
        order.removeItemById(itemId);
        return true;
    }

    public boolean advanceOrderStatus(int orderId){
        if(orderId <=0){
            throw new IllegalArgumentException("You must provide valid data!");
        }
        Order order = findOrderById(orderId);
        if(order == null){
            return false;
        }
        return order.advanceStatus();
    }

    public boolean updateItemPrice(String itemId, double newPrice){
        if(itemId == null || itemId.isBlank()){
            throw new IllegalArgumentException("Item id cannot be null or blank!");
        }
        if(newPrice < 0){
            throw new IllegalArgumentException("The price cannot be negative!");
        }
        OrderItem item = findItemById(itemId);
        if(item == null){
            return false;
        }
        item.setPrice(newPrice);
        return true;
    }

    public ArrayList<OrderItem> getAvailableMenuItems(){
        ArrayList<OrderItem> availableItems = new ArrayList<>();
        for(OrderItem item : menu){
            if(item.isAvailable()){
                availableItems.add(item);
            }
        }
        return availableItems;
    }

    public double calculateTotalRevenue(){
        double sum = 0;
        for(Order order : orders){
            if(order.getStatus() == OrderStatus.PREPARED){
                sum += order.calculateTotal();
            }
        }
        return sum;
    }

    public ArrayList<Order> getOrderByStatus(OrderStatus status){
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null!");
        }
        if(status != OrderStatus.NEW && status != OrderStatus.PREPARING && status != OrderStatus.PREPARED){
            throw new IllegalArgumentException("You must provide valid data!");
        }
        ArrayList<Order> byStatus = new ArrayList<>();
        for(Order order : orders){
            if(status == order.getStatus()){
               byStatus.add(order);
            }
        }
        return byStatus;
    }

    public ArrayList<Order> getOrderByCustomer(String customerName){
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("You must provide valid data!");
        }
        String target = customerName.trim().toUpperCase();
        ArrayList<Order> byName = new ArrayList<>();
        for(Order order : orders){
            if(target.equalsIgnoreCase(order.getCustomerName())){
                byName.add(order);
            }
        }
        return byName;
    }

    /*
    OrderStatus selectedStatus = switch (choice) {
        case 1 -> OrderStatus.NEW;
        case 2 -> OrderStatus.PREPARING;
        case 3 -> OrderStatus.PREPARED;
        default -> throw new IllegalArgumentException("Invalid status option: " + choice);
    };
    order.setStatus(selectedStatus);*/

}
