package models;

public class Electronics extends Product{
    private int warrantyPeriod;

    public Electronics(String productId, String name, double price,int warrantyPeriod) {
        super(productId,name,price);
        this.warrantyPeriod = warrantyPeriod;
    }

    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }

    @Override
    public String getDescription() {
        return "The electronic product description:\tId: " + getProductId() + "\tName: " + getName() + "\tPrice: " + price + "\tWarrantyPeriod: " + warrantyPeriod;
    }
}
