package com.serv;
import com.productdata.Product;
import com.productdata.Productdao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.List;

@WebServlet("/order")
public class Orderservlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        int orderQty = Integer.parseInt(req.getParameter("quantity"));

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        Productdao p1 =
                context.getBean("productdaoimpl", Productdao.class);

        List<Product> list = p1.get();

        boolean found = false;

        for(Product p : list){

            if(p.getId() == id){

                found = true;

                int currentQty = p.getQuantity();

                if(currentQty >= orderQty){

                    int newQty = currentQty - orderQty;

                    p1.updateQuantity(id, newQty);

                    req.setAttribute("msg",
                            "Order placed successfully");

                }
                else{

                    req.setAttribute("msg",
                            "Insufficient stock available");
                }
            }
        }

        if(!found){
            req.setAttribute("msg",
                    "Product not found");
        }

        req.getRequestDispatcher("orderresult.jsp")
                .forward(req, resp);
    }
}
