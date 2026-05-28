package com.productdata;

import java.util.List;

public interface Productdao {
    public int insert(Product product);
    public List<Product> get();
    public void remove(int id);
    void updateQuantity(int id,int quantity);

}
