package service;
import model.OrderItem;
import model.Order;

import java.util.ArrayList;

public class CafeManager {
    ArrayList<OrderItem> menu = new ArrayList<>();
    ArrayList<Order> orders = new ArrayList<>();

    public boolean hasThisIdItem(String itemId){
        if(itemId == null) return false;
        for(int i = 0; i < menu.size(); i++){
            OrderItem current = menu.get(i);
            if(current != null && current.getItemId() != null && current.getItemId().equalsIgnoreCase(itemId)){
                return true;
            }
        }
        return false;
    }

    public boolean addMenuItem(OrderItem item){
        if(item == null || item.getItemId()== null) return false;
        if(hasThisIdItem(item.getItemId())){
            return false;
        }
        menu.add(item);
        return true;
    }

    public ArrayList<OrderItem> getItemByCategory(String category){
        ArrayList<OrderItem> result = new ArrayList<>();
        for(int i = 0; i < menu.size(); i++){
            if(menu.get(i).getCategory().equalsIgnoreCase(category)) {
                result.add(menu.get(i));
            }
        }
        return result;
    }

}
