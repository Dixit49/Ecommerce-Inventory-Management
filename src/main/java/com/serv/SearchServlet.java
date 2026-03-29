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

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        Productdao p1 =
                context.getBean("productdaoimpl", Productdao.class);


        List<Product> products = p1.get();
        quickSort(products,0,products.size()-1);
        Product foundProduct = binarySearch(products, id);

        if(foundProduct != null){

            req.setAttribute("product", foundProduct);

        }
        else{

            req.setAttribute("msg",
                    "Product not found");
        }

        RequestDispatcher rd =
                req.getRequestDispatcher("searchresult.jsp");

        rd.forward(req, resp);
    }


    public Product binarySearch(List<Product> products, int targetId){

        int low = 0;
        int high = products.size() - 1;

        while(low <= high){

            int mid = (low + high) / 2;

            Product midProduct = products.get(mid);

            if(midProduct.getId() == targetId){

                return midProduct;
            }

            else if(midProduct.getId() < targetId){

                low = mid + 1;
            }

            else{

                high = mid - 1;
            }
        }

        return null;
    }


    public static void quickSort(List<Product> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);

            quickSort(list, low, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, high);
        }
    }

    private static int partition(List<Product> list, int low, int high) {
        int pivot = list.get(high).getId(); // pivot = last element ID
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).getId() < pivot) {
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