package models;

public class PremiumUser extends RegularUser{
    private String membershipLevel;

    public String getMembershipLevel() {
        return membershipLevel;
    }

    public PremiumUser(String username, String membershipLevel) {
        super(username);
        this.membershipLevel = membershipLevel;
    }

    @Override
    public void addProductToCart(Product product) {
        Product discountedProduct;
        double discountedPrice = product.getPrice() * 0.95;
        if (product instanceof Electronics) {
            Electronics e = (Electronics) product;
            discountedProduct = new Electronics(
                    e.getProductId(), e.getName(), discountedPrice, e.getWarrantyPeriod()
            );
        } else if (product instanceof Clothing) {
            Clothing c = (Clothing) product;
            discountedProduct = new Clothing(
                    c.getProductId(), c.getName(), discountedPrice, c.getSize()
            );
        } else {
            discountedProduct = new Product(product.getProductId(), product.getName(), product.getPrice() * 0.95) {
                @Override
                public String getDescription() {
                    return "Discounted product: " + getName();
                }
            };
        }
        super.addProductToCart(discountedProduct);
    }
}
