package com.serv;

import com.productdata.Product;
import com.productdata.Productdao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.List;
@WebServlet("/sortquantity")
public class SortbyQuantity extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
        Productdao p1= context.getBean("productdaoimpl",Productdao.class);
        List<Product> products=p1.get();
        quickSort(products,0,products.size()-1);
        req.setAttribute("plist", products);

        RequestDispatcher rd = req.getRequestDispatcher("view.jsp");
        rd.forward(req, resp);
    }
    public static void quickSort(List<Product> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);

            quickSort(list, low, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, high);
        }
    }

    private static int partition(List<Product> list, int low, int high) {
        int pivot = list.get(high).getQuantity(); // pivot = last element ID
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).getQuantity() < pivot) {
                i++;
                swap(list, i, j);
            }
        }

        swap(list, i + 1, high);
        return i + 1;
    }

    private static void swap(List<Product> list, int i, int j) {
        Product temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

}
