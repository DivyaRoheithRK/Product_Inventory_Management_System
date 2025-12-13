package dao;

import model.Product;
import util.DBConnection;
import java.sql.*;

public class ProductDAO {

    public void addProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO products VALUES (product_seq.NEXTVAL, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setInt(2, p.getQuantity());
            ps.setDouble(3, p.getPrice());

            ps.executeUpdate();
            System.out.println("Product added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM products");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | Qty: " +
                    rs.getInt(3) + " | Price: " +
                    rs.getDouble(4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateQuantity(int id, int qty) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE products SET quantity=? WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, qty);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Quantity updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
