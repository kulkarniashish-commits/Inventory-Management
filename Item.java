
public class Item {
    private String itemCode;
    private String itemName;
    private double price;
    private int quantity;

    public Item(String itemCode, String itemName,
                double price, int quantity) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getItemCode() {
        return itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void displayItem() {
        System.out.println(
            itemCode + " | " + itemName + " | "
            + price + " | " + quantity
        );
    }
}
