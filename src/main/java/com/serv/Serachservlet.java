package com.serv;

import com.productdata.Product;
import com.productdata.Productdao;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.style.ToStringCreator;

import java.util.List;

public class Serachservlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse resp){
        int r= Integer.parseInt(req.getParameter("id"));
        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
        Productdao p1=context.getBean("productdao",Productdao.class);
        List<Product> list=p1.get();
        for (Product p :list){
            if(p.getId() ==r){
                System.out.println( "id "+ p.getId() + "name" + p.getName() + "price "+p.getPrice() +"quantity" + p.getQuantity());
            }
        }
    }
}
