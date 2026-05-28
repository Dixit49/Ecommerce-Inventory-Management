package com.serv;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/web")
public class LoginServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
          String password= req.getParameter("password");
          if(password.equals("ecom")){
              resp.sendRedirect("choose.jsp");
          }
          else{
              resp.sendRedirect("index.jsp");
          }
    }
}
