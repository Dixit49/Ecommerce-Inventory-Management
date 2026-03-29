package com.serv;

import com.productdata.Product;
import com.productdata.Productdao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

@WebServlet("/add")
public class Addservlet extends HttpServlet  {
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id=Integer.parseInt(req.getParameter("id"));
        String name=req.getParameter("name");
        int price=Integer.parseInt(req.getParameter("price"));
        int quantity= Integer.parseInt(req.getParameter("quantity"));
        Product product=new Product(id,name,price,quantity);
        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
        Productdao p1=context.getBean("productdaoimpl",Productdao.class);
        p1.insert(product);
        System.out.println("id :"+ product.getId() +"name :"+ product.getName() + "price " + product.getPrice() +"quantity"+ quantity);
        resp.sendRedirect("end.jsp");
    }
}
