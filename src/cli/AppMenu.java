package cli;

import model.Order;
import model.OrderItem;
import service.CafeManager;
import model.OrderStatus;

import java.util.ArrayList;
import java.util.Scanner;

public class AppMenu {
    private final CafeManager manager;
    private final Scanner scanner;

    public AppMenu() {
        this.manager = new CafeManager();
        this.scanner = new Scanner(System.in);
    }

    public static void printMainMenu() {
        System.out.println("============================");
        System.out.println("        CAFE MANAGER        ");
        System.out.println("============================");
        System.out.println("=   1. Menu management     =");
        System.out.println("=   2. Order management    =");
        System.out.println("=   3. Search & Filters    =");
        System.out.println("=   4. Reports             =");
        System.out.println("=   0. Exit                =");
        System.out.println("============================");
    }

    public int readInt(String message){
        while(true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public double readDouble(String message){
        while(true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public String readString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public boolean readYesNo(String message){
        System.out.print(message);
        String line = scanner.nextLine().trim();
        return line.equalsIgnoreCase("y");
    }

    public void start(){
        boolean running = true;
        while(running) {
            printMainMenu();
            int option = readInt("Choose an option: ");
            switch (option) {
                case 1 -> menuManagement();
                case 2 -> orderManagement();
                case 3 -> searchManagement();
                case 4 -> reportManagement();
                case 0 -> {
                    running = false;
                    System.out.println("---- SYSTEM EXIT ----");
                }
                default -> System.out.println("Invalid option. Try again!");
            }
        }
        scanner.close();
    }

    private void menuManagement() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- MENU MANAGEMENT ---");
            System.out.println("1. Add item to menu");
            System.out.println("2. Find item by ID");
            System.out.println("3. Show items by category");
            System.out.println("4. Show available items");
            System.out.println("5. Set item availability");
            System.out.println("6. Update item price");
            System.out.println("0. Back");
            int option = readInt("Choose an option: ");
            switch (option) {
                case 1 -> addMenuItem();
                case 2 -> findItemById();
                case 3 -> showItemsByCategory();
                case 4 -> showAvailableItems();
                case 5 -> setItemAvailability();
                case 6 -> updateItemPrice();
                case 0 -> back = true;
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    private void addMenuItem() {
        try {
            String id = readString("Item ID: ");
            String name = readString("Name: ");
            double price = readDouble("Price: ");
            String category = readString("Category: ");
            boolean available = readYesNo("Available now? (y/n): ");

            OrderItem item = new OrderItem(id, name, price, category, available);
            if (manager.addMenuItem(item)) {
                System.out.println("Item added successfully.");
            } else {
                System.out.println("An item with this ID already exists.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void findItemById(){
        String id = readString("Item ID: ");
        OrderItem item = manager.findItemById(id);
        if (item == null){
            System.out.println("Item not found.");
        } else {
            System.out.println(item);
        }
    }

    public void showItemsByCategory(){
        String category = readString("Category: ");
        ArrayList<OrderItem> items = manager.getMenuItemsByCategory(category);
        if (items.isEmpty()) {
            System.out.println("No items found.");
        } else {
            for (OrderItem i : items) {
                System.out.println(i);
            }
        }
    }

    public void showAvailableItems(){
        ArrayList<OrderItem> items = manager.getAvailableMenuItems();
        if (items.isEmpty()) {
            System.out.println("No items found.");
        } else {
            for (OrderItem i : items) {
                System.out.println(i);
            }
        }
    }

    public void setItemAvailability(){
        String id = readString("Item ID: ");
        boolean available = readYesNo("Available? (y/n): ");
        boolean result = manager.setItemAvailability(id, available);
        if(result){
            System.out.println("Updated successfully!");
        } else {
            System.out.println("Item not found.");
        }
    }

    public void updateItemPrice(){
        String id = readString("Item ID: ");
        double price = readDouble("Price: ");
        boolean result = manager.updateItemPrice(id, price);
        if(result){
            System.out.println("Updated successfully!");
        } else {
            System.out.println("Item not found.");
        }
    }


    public void orderManagement(){
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- ORDER MANAGEMENT ---");
            System.out.println("1. Create order");
            System.out.println("2. Add item to order");
            System.out.println("3. Remove item from order");
            System.out.println("4. Advance order status");
            System.out.println("5. Show order details");
            System.out.println("0. Back");
            int option = readInt("Choose an option: ");
            switch (option) {
                case 1 -> createOrder();
                case 2 -> addItemToOrder();
                case 3 -> removeItemFromOrder();
                case 4 -> advanceOrderStatus();
                case 5 -> showOrderDetailes();
                case 0 -> back = true;
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    public void createOrder(){
        int id = readInt("Order ID:");
        String name = readString("Customer name: ");
        boolean result = manager.createOrder(id, name);
        if(result){
            System.out.println("Created successfully!");
        } else {
            System.out.println("Error occurred.");
        }
    }

    public void addItemToOrder(){
        int orderId = readInt("Order ID:");
        String itemId = readString("Item ID: ");
        boolean result = manager.addItemToOrder(orderId, itemId);
        if(result){
            System.out.println("Added successfully!");
        } else {
            System.out.println("Error occurred.");
        }
    }

    public void removeItemFromOrder(){
        int orderId = readInt("Order ID:");
        String itemId = readString("Item ID: ");
        boolean result = manager.removeItemFromOrder(orderId, itemId);
        if(result){
            System.out.println("Removed successfully!");
        } else {
            System.out.println("Error occurred.");
        }
    }

    public void advanceOrderStatus(){
        int orderId = readInt("Order ID:");
        boolean result = manager.advanceOrderStatus(orderId);
        if(result){
            System.out.println("Advanced successfully!");
        } else {
            System.out.println("Error occurred.");
        }
    }

    public void showOrderDetailes(){
        int orderId = readInt("Order ID:");
        Order order = manager.findOrderById(orderId);
        System.out.println("Order " + orderId + " details:");
        System.out.println(order);
    }

    public void searchManagement(){

    }

    public void reportManagement(){

    }
}
