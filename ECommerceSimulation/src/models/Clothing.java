package models;

public class Clothing extends Product{
    private String size;

    public Clothing(String productId, String name, double price,String size) {
        super(productId,name,price);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    @Override
    public String getDescription() {
        return "The clothing description:\tId: " + getProductId() + "\tName: " + getName() + "\tPrice: " + price + "\tSize: " + size;
    }
}
