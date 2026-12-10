
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Inventory {

    private HashMap<String, Item> items = new HashMap<>();

    public void addItem(Item item) {
        items.put(item.getItemCode(), item);
        System.out.println("Item added successfully!");
    }

    public void displayInventory() {
        System.out.println("\n--- Inventory List ---");

        for (Item item : items.values()) {
            item.displayItem();
        }
    }

    public void sortByName() {
        List<Item> list = new ArrayList<>(items.values());

        list.sort(Comparator.comparing(Item::getItemName));

        System.out.println("\n--- Sorted by Name ---");
        for (Item item : list) {
            item.displayItem();
        }
    }

    public void sortByPrice() {
        List<Item> list = new ArrayList<>(items.values());

        list.sort(Comparator.comparingDouble(Item::getPrice));

        System.out.println("\n--- Sorted by Price ---");
        for (Item item : list) {
            item.displayItem();
        }
    }

    public void sortByQuantity() {
        List<Item> list = new ArrayList<>(items.values());

        list.sort(Comparator.comparingInt(Item::getQuantity));

        System.out.println("\n--- Sorted by Quantity ---");
        for (Item item : list) {
            item.displayItem();
        }
    }

    public void lowStockReport(int limit) {
        System.out.println("\n--- Low Stock Report ---");

        boolean found = false;

        for (Item item : items.values()) {
            if (item.getQuantity() <= limit) {
                item.displayItem();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock items.");
        }
    }
}
