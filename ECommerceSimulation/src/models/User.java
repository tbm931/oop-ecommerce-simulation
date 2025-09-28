package models;

import java.util.List;

public interface User {
    public String getUsername();
    void addProductToCart(Product product);
    List<Product> getCartContents();
}
