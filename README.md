## Cafe Manager - Study Project to practice ArrayList

This is a Java console app for managing a cafe's menu and orders.
I started this project to practice data structures, and I first planned to use several of them. It turned out that I could build this project with just one, so I chose to go deep into ArrayList. 

## What I practiced
- ArrayList operations
- Core OOP
- Validation rules
- Exception handling
- File writing
- Formatting

## How to run
1. Open the project in IntelliJ IDEA.
2. Run Main.
The app starts with sample data, so every menu option has something to show. Exported reports appear in the `exports/` folder, which is created automatically.

## Project structure
```
src/
├── model/     OrderItem, Order, OrderStatus
├── service/   CafeManager (all list logic), ReportService, FileExporter
├── cli/       AppMenu (menu), Read (input handling)
└── Main.java  
```

## Example of the running app
```
============================
        CAFE MANAGER
============================
=   1. Menu management     =
=   2. Order management    =
=   3. Reports/Export      =
=   0. Exit                =
============================
Choose an option: 2

--- ORDER MANAGEMENT ---
1. Create order
2. Add item to order
3. Remove item from order
4. Advance order status
5. Show order details
6. Show orders by customer name
7. Show orders by status
0. Back
Choose an option: 7

Status (NEW/PREPARING/PREPARED): PREPARING

Order 1 | Customer: Ana | Status: PREPARING | Total: 80.0
Items:
  C1 | Espresso   | 25.0MDL | Category: Coffee  | Available: Yes
  D1 | Cheesecake | 55.0MDL | Category: Dessert | Available: Yes
 
Order 6 | Customer: Maria | Status: PREPARING | Total: 162.0
Items:
  S2 | Caesar Salad           | 75.0MDL | Category: Food    | Available: Yes
  T1 | Green Tea              | 22.0MDL | Category: Tea     | Available: Yes
  D4 | Chocolate Fondant Cake | 65.0MDL | Category: Dessert | Available: Yes
```
