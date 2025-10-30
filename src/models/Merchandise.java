package models;

public class Merchandise {
    private int id;
    private String name;
    private String type;
    private String size;
    private String color;
    private int costPrice;
    private int sellPrice;
    private int currentStock;

    public Merchandise(int id, String name, String type, String size, String color,
                       int costPrice, int sellPrice, int currentStock) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.size = size;
        this.color = color;
        this.costPrice = costPrice;
        this.sellPrice = sellPrice;
        this.currentStock = currentStock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getSize() { return size; }
    public String getColor() { return color; }
    public int getCostPrice() { return costPrice; }
    public int getSellPrice() { return sellPrice; }
    public int getCurrentStock() { return currentStock; }

    public int getProfitPerItem() {
        return sellPrice - costPrice;
    }
}
