package com.productdata;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class Productdaoimpl implements Productdao {
        private JdbcTemplate jdbcTemplate;
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate=jdbcTemplate;
    }
    private JdbcTemplate getjdbctemplate(){
        return jdbcTemplate;
    }

    @Override
    public int insert(Product p) {
        String query="insert into product(id,name,price,quantity) values(?,?,?,?)";
        int r=this.jdbcTemplate.update(query,p.getId(),p.getName(),p.getPrice(),p.getQuantity());
        return r;

    }

    @Override
    public List<Product> get() {
       String query="select * from product";
        RowMapper<Product> rowMapper=new com.studentdata.Rowmapperimpl();
       return this.jdbcTemplate.query(query,rowMapper);
    }
    @Override
    public void updateQuantity(int id, int quantity) {

        String query =
                "update product set quantity=? where id=?";

        jdbcTemplate.update(query, quantity, id);
    }
    @Override
    public void remove(int id) {
        String query = "delete from product where id = ?";
        int result = this.jdbcTemplate.update(query, id);

        if (result > 0) {
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("No product found with given ID");
        }
    }
}
