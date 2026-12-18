package coffeeshopOrder.dao;

import java.sql.*;
import coffeeshopOrder.entity.Product;
import coffeeshopOrder.util.DBConnection;

public class ProductDAO {

    public void save(Product p) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "INSERT INTO product(name,price) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.executeUpdate();
            System.out.println("Product Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Product getById(int id) {
        Product p = null;
        try (Connection con = DBConnection.getConnection()) {
            String q = "SELECT * FROM product WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Product();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    public void update(Product p) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "UPDATE product SET name=?, price=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getId());
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Updated" : "Product not found");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String q = "DELETE FROM product WHERE id=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Deleted" : "Product not found");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}