package service;

import model.Order;
import model.OrderItem;
import model.OrderStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

public class ReportService {
    private static final int WIDTH = 54;
    private static final DateTimeFormatter TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final CafeManager manager;

    public ReportService(CafeManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("Manager cannot be null!");
        }
        this.manager = manager;
    }

    private String header(String title) {
        StringBuilder sb = new StringBuilder();
        sb.append(line('=')).append("\n");
        sb.append(" CAFE MANAGER - ").append(title).append("\n");
        sb.append(" Generated: ").append(LocalDateTime.now().format(TIMESTAMP)).append("\n");
        sb.append(line('=')).append("\n\n");
        return sb.toString();
    }

    private String line(char symbol) {
        return String.valueOf(symbol).repeat(WIDTH);
    }

    private String cut(String text, int maxLength) {
        if (text == null) {
            return "";
        }
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength);
    }

    // REPORT 1
    public String buildMenuReport() {
        ArrayList<OrderItem> items = manager.getAllMenuItems();
        StringBuilder sb = new StringBuilder();
        sb.append(header("MENU REPORT"));

        if (items.isEmpty()) {
            sb.append("(no menu items)\n");
            return sb.toString();
        }

        sb.append(String.format(Locale.US, "%-5s %-12s %-10s %12s  %s%n",
                "ID", "Name", "Category", "Price (MDL)", "Available"));
        sb.append(line('-')).append("\n");

        int availableCount = 0;
        for (OrderItem item : items) {
            sb.append(String.format(Locale.US, "%-5s %-12s %-10s %12.2f  %s%n",
                    cut(item.getItemId(), 5),
                    cut(item.getName(), 12),
                    cut(item.getCategory(), 10),
                    item.getPrice(),
                    item.isAvailable() ? "Yes" : "No"));
            if (item.isAvailable()) {
                availableCount++;
            }
        }

        sb.append(line('-')).append("\n");
        sb.append("Total items: ").append(items.size())
                .append(" | Available: ").append(availableCount)
                .append(" | Unavailable: ").append(items.size() - availableCount)
                .append("\n");
        return sb.toString();
    }

    // REPORT 2
    public String buildOrdersReport() {
        ArrayList<Order> orders = manager.getAllOrders();
        StringBuilder sb = new StringBuilder();
        sb.append(header("ORDERS REPORT"));

        if (orders.isEmpty()) {
            sb.append("(no orders)\n");
            return sb.toString();
        }

        for (Order order : orders) {
            sb.append("Order #").append(order.getOrderId())
                    .append(" | Customer: ").append(order.getCustomerName())
                    .append(" | Status: ").append(order.getStatus())
                    .append("\n");

            ArrayList<OrderItem> items = order.getItems();
            if (items.isEmpty()) {
                sb.append("  (no items)\n");
            } else {
                for (OrderItem item : items) {
                    sb.append(String.format(Locale.US, "  %-5s %-12s %8.2f MDL%n",
                            cut(item.getItemId(), 5),
                            cut(item.getName(), 12),
                            item.getPrice()));
                }
            }
            sb.append(String.format(Locale.US, "  Total: %.2f MDL%n", order.calculateTotal()));
            sb.append(line('-')).append("\n");
        }

        sb.append("Total orders: ").append(orders.size()).append("\n");
        return sb.toString();
    }

    // REPORT 3
    public String buildSummaryReport() {
        int newCount = manager.getOrderByStatus(OrderStatus.NEW).size();
        int preparingCount = manager.getOrderByStatus(OrderStatus.PREPARING).size();
        int preparedCount = manager.getOrderByStatus(OrderStatus.PREPARED).size();
        int total = newCount + preparingCount + preparedCount;

        StringBuilder sb = new StringBuilder();
        sb.append(header("SUMMARY"));
        sb.append("Orders by status\n");
        sb.append(String.format(Locale.US, "  %-11s %d%n", "NEW:", newCount));
        sb.append(String.format(Locale.US, "  %-11s %d%n", "PREPARING:", preparingCount));
        sb.append(String.format(Locale.US, "  %-11s %d%n", "PREPARED:", preparedCount));
        sb.append(String.format(Locale.US, "  %-11s %d%n", "TOTAL:", total));
        sb.append("\n");
        sb.append(String.format(Locale.US, "Revenue (PREPARED orders only): %.2f MDL%n",
                manager.calculateTotalRevenue()));
        return sb.toString();
    }
}