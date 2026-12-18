package coffeeshopOrder.dao;

import java.sql.*;
import coffeeshopOrder.entity.Order;
import coffeeshopOrder.util.DBConnection;

public class OrderDAO {

    public void save(Order o) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "INSERT INTO orders(productId,quantity,total) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, o.getProductId());
            ps.setInt(2, o.getQuantity());
            ps.setDouble(3, o.getTotal());
            ps.executeUpdate();
            System.out.println("Order Placed");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}