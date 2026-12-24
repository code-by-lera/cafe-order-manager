import cli.AppMenu;
import model.OrderItem;
import service.CafeManager;
import service.FileExporter;
import service.ReportService;
import service.ReviewManager;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        CafeManager manager = new CafeManager();
        ReviewManager reviewManager = new ReviewManager();

        // Test Data
        manager.addMenuItem(new OrderItem("C1", "Espresso", 25, "Coffee", true));
        manager.addMenuItem(new OrderItem("C2", "Latte", 40, "Coffee", true));
        manager.addMenuItem(new OrderItem("C3", "Cappuccino", 38, "Coffee", true));
        manager.addMenuItem(new OrderItem("C4", "Americano", 30, "Coffee", true));
        manager.addMenuItem(new OrderItem("T1", "Green Tea", 22, "Tea", true));
        manager.addMenuItem(new OrderItem("T2", "Black Tea", 20, "Tea", true));
        manager.addMenuItem(new OrderItem("D1", "Cheesecake", 55, "Dessert", true));
        manager.addMenuItem(new OrderItem("D2", "Brownie", 35, "Dessert", false)); // unavailable
        manager.addMenuItem(new OrderItem("D3", "Croissant", 28, "Bakery", true));
        manager.addMenuItem(new OrderItem("D4", "Chocolate Fondant Cake", 65, "Dessert", true)); // long name
        manager.addMenuItem(new OrderItem("S1", "Sandwich", 60, "Food", true));
        manager.addMenuItem(new OrderItem("S2", "Caesar Salad", 75, "Food", true));
        manager.addMenuItem(new OrderItem("B1", "Orange Juice", 32, "Drinks", true));
        manager.addMenuItem(new OrderItem("B2", "Lemonade", 27, "Drinks", true));

        // Order 1
        manager.createOrder(1, "Ana");
        manager.addItemToOrder(1, "C1");
        manager.addItemToOrder(1, "D1");
        manager.advanceOrderStatus(1);

        // Order 2
        manager.createOrder(2, "Mihai");
        manager.addItemToOrder(2, "C2");
        manager.addItemToOrder(2, "C2");
        manager.addItemToOrder(2, "D1");
        manager.advanceOrderStatus(2);
        manager.advanceOrderStatus(2);

        // Order 3
        manager.createOrder(3, "Elena");
        manager.addItemToOrder(3, "C1");
        manager.addItemToOrder(3, "B2");

        // Order 4
        manager.createOrder(4, "Ana");
        manager.addItemToOrder(4, "C3");
        manager.addItemToOrder(4, "D3");
        manager.advanceOrderStatus(4);
        manager.advanceOrderStatus(4);

        // Order 5
        manager.createOrder(5, "Victor");
        manager.addItemToOrder(5, "S1");
        manager.addItemToOrder(5, "B1");
        manager.advanceOrderStatus(5);
        manager.advanceOrderStatus(5);

        // Order 6
        manager.createOrder(6, "Maria");
        manager.addItemToOrder(6, "S2");
        manager.addItemToOrder(6, "T1");
        manager.addItemToOrder(6, "D4");
        manager.advanceOrderStatus(6);

        // Order 7
        manager.createOrder(7, "Ion");

        reviewManager.addReview("ana@gmail.com", "Great coffee, nice place");
        reviewManager.addReview("mihai.pop@mail.example.com", "The LATTE was too sweet but the staff was friendly");
        reviewManager.addReview("elena@yahoo.com", "gREAT cheesecake, will come back in 2027");
        reviewManager.addReview("victor@gmail.com", "Terrible service. The coffee was cold and the waiter was rude");
        reviewManager.addReview("maria@outlook.com", "Loved the croissant!!! Best bakery in town, 10/10");
        reviewManager.addReview("dana@gmail.com", "Wow");
        reviewManager.addReview("ion@mail.md", "Was it a car or a cat I saw?");
        reviewManager.addReview("sofia@gmail.com", "   Cozy place,   good   wifi   ");
        reviewManager.addReview("andrei@yahoo.com", "Espresso 25 MDL, cheesecake 55 MDL, prices are fair");
        reviewManager.addReview("lina@gmail.com", "Level");

        //Start the app
        ReportService reportService = new ReportService(manager);
        FileExporter exporter = new FileExporter();
        new AppMenu(manager, reportService, exporter, reviewManager).start();
    }
}