package com.productdata;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class Product {
    int id;
    String name;
    int price;
    int quantity;
    public Product(){}

    public Product(int id, String name, int price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    static void main() {
        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
       Productdao p1= context.getBean("productdaoimpl",Productdao.class);
        List<Product> list=p1.get();
        for (Product p: list){
            System.out.println("name "+ p.getName() + "id" + p.getId() +"price" + p.getPrice() + "quan" + p.getQuantity());
        }
    }
}
