package com.studentdata;

import com.productdata.Product;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Rowmapperimpl implements RowMapper<Product> {

    @Override
    public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
        Product p=new Product();
        p.setId(rs.getInt(1));
        p.setName(rs.getString(2));
        p.setPrice(rs.getInt(3));
        p.setQuantity(rs.getInt(4));
        return p;
    }
}
