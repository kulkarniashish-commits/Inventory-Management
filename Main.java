
public class Main {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        // Adding inventory items
        inventory.addItem(
            new Item("P101", "Laptop", 55000, 5)
        );

        inventory.addItem(
            new Item("P102", "Mouse", 500, 20)
        );

        inventory.addItem(
            new Item("P103", "Keyboard", 1200, 3)
        );

        inventory.addItem(
            new Item("P104", "Monitor", 12000, 8)
        );

        inventory.addItem(
            new Item("P105", "Printer", 8000, 2)
        );

        // Display inventory
        inventory.displayInventory();

        // Sorting operations
        inventory.sortByName();
        inventory.sortByPrice();
        inventory.sortByQuantity();

        // Low stock report
        inventory.lowStockReport(5);
    }
}
