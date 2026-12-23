package cli;

import model.Order;
import model.OrderItem;
import service.CafeManager;
import model.OrderStatus;
import service.FileExporter;
import service.ReportService;

import java.util.ArrayList;

public class AppMenu {
    private final CafeManager manager;
    private final ReportService reportService;
    private final FileExporter exporter;
    private final Read read;

    public AppMenu(CafeManager manager, ReportService reportService, FileExporter exporter) {
        this.manager = manager;
        this.reportService = reportService;
        this.exporter = exporter;
        this.read = new Read();
    }

    public static void printMainMenu() {
        System.out.println("============================");
        System.out.println("        CAFE MANAGER        ");
        System.out.println("============================");
        System.out.println("=   1. Menu management     =");
        System.out.println("=   2. Order management    =");
        System.out.println("=   3. Reports/Export      =");
        System.out.println("=   0. Exit                =");
        System.out.println("============================");
    }

    public void start(){
        boolean running = true;
        while(running) {
            printMainMenu();
            int option = read.readInt("Choose an option: ");
            switch (option) {
                case 1 -> menuManagement();
                case 2 -> orderManagement();
                case 3 -> reportManagement();
                case 0 -> {
                    running = false;
                    System.out.println("---- SYSTEM EXIT ----");
                }
                default -> System.out.println("Invalid option. Try again!");
            }
        }
    }

    // Option 1 - Menu Management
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
            int option = read.readInt("Choose an option: ");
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
            String id = read.readString("Item ID: ");
            String name = read.readString("Name: ");
            double price = read.readPositiveDouble("Price: ");
            String category = read.readString("Category: ");
            boolean available = read.readYesNo("Available now? (y/n): ");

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
        String id = read.readString("Item ID: ");
        OrderItem item = manager.findItemById(id);
        if (item == null){
            System.out.println("Item not found.");
        } else {
            System.out.println(item);
        }
    }

    public void showItemsByCategory(){
        String category = read.readString("Category: ");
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
        String id = read.readString("Item ID: ");
        boolean available = read.readYesNo("Available? (y/n): ");
        boolean result = manager.setItemAvailability(id, available);
        if(result){
            System.out.println("Updated successfully!");
        } else {
            System.out.println("Item not found.");
        }
    }

    public void updateItemPrice(){
        String id = read.readString("Item ID: ");
        double price = read.readPositiveDouble("Price: ");
        boolean result = manager.updateItemPrice(id, price);
        if(result){
            System.out.println("Updated successfully!");
        } else {
            System.out.println("Item not found.");
        }
    }

    // Option 2 - Order Management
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
            System.out.println("6. Show orders by customer name");
            System.out.println("7. Show orders by status");
            System.out.println("0. Back");
            int option = read.readInt("Choose an option: ");
            switch (option) {
                case 1 -> createOrder();
                case 2 -> addItemToOrder();
                case 3 -> removeItemFromOrder();
                case 4 -> advanceOrderStatus();
                case 5 -> showOrderDetails();
                case 6 -> showOrderByCustomer();
                case 7 -> showOrderByStatus();
                case 0 -> back = true;
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    public void createOrder(){
        int id = read.readPositiveInt("Order ID:");
        String name = read.readString("Customer name: ");
        boolean result = manager.createOrder(id, name);
        if(result){
            System.out.println("Created successfully!");
        } else {
            System.out.println("Error occurred.");
        }
    }

    public void addItemToOrder(){
        int orderId = read.readPositiveInt("Order ID: ");
        String itemId = read.readString("Item ID: ");
        try {
            boolean result = manager.addItemToOrder(orderId, itemId);
            if(result){
                System.out.println("Added successfully!");
            } else {
                System.out.println("Order or item not found.");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void removeItemFromOrder(){
        int orderId = read.readPositiveInt("Order ID:");
        String itemId = read.readString("Item ID: ");
        try {
            boolean result = manager.removeItemFromOrder(orderId, itemId);
            if (result) {
                System.out.println("Removed successfully!");
            } else {
                System.out.println("Error occurred.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void advanceOrderStatus(){
        int orderId = read.readPositiveInt("Order ID:");
        try {
            boolean result = manager.advanceOrderStatus(orderId);
            if (result) {
                System.out.println("Advanced successfully!");
            } else {
                System.out.println("Error occurred.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showOrderDetails(){
        int orderId = read.readPositiveInt("Order ID:");
        Order order = manager.findOrderById(orderId);
        System.out.println("Order " + orderId + " details:");
        System.out.println(order);
    }

    public void showOrderByCustomer(){
        String name = read.readString("Customer name: ");
        ArrayList<Order> orders = manager.getOrderByCustomer(name);
        for(Order order : orders){
            System.out.println(order);
        }
    }

    public void showOrderByStatus(){
        String input = read.readString("Status (NEW/PREPARING/PREPARED): ");
        try {
            OrderStatus status = OrderStatus.valueOf(input.toUpperCase());
            ArrayList<Order> orders = manager.getOrderByStatus(status);
            if (orders.isEmpty()) {
                System.out.println("No orders found.");
            } else {
                for (Order order : orders) {
                    System.out.println(order);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status provided.");
        }
    }

    // Option 3 - Report Management
    public void reportManagement(){
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- REPORT MANAGEMENT ---");
            System.out.println("1. Menu Report");
            System.out.println("2. Order Report");
            System.out.println("3. Summary Report");
            System.out.println("0. Back");
            int option = read.readInt("Choose an option: ");
            switch (option) {
                case 1 -> exportMenu();
                case 2 -> exportOrders();
                case 3 -> exportSummary();
                case 0 -> back = true;
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    public void exportMenu(){
        String text = reportService.buildMenuReport();
        String file = exporter.write("menu", text);
        if (file == null) {
            System.out.println("Export failed.");
        } else {
            System.out.println("Exported to " + file);
        }
    }

    public void exportOrders(){
        String text = reportService.buildOrdersReport();
        String file = exporter.write("orders", text);
        if (file == null) {
            System.out.println("Export failed.");
        } else {
            System.out.println("Exported to " + file);
        }
    }

    public void exportSummary(){
        String text = reportService.buildSummaryReport();
        String file = exporter.write("summary", text);
        if (file == null) {
            System.out.println("Export failed.");
        } else {
            System.out.println("Exported to " + file);
        }
    }
}
