package com.serv;

import com.productdata.Product;
import com.productdata.Productdao;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.List;

@WebServlet("/display")
public class Displayservlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
        Productdao p1= context.getBean("productdaoimpl",Productdao.class);
        List<Product> products=p1.get();
        request.setAttribute("plist", products);

        RequestDispatcher rd = request.getRequestDispatcher("view.jsp");
        rd.forward(request, response);
    }
}