package database;

import model.Product;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    //  INSERT
    public boolean insertProduct(Product product) {
        String sql = "INSERT INTO product (name, price, quantity) VALUES (?, ?, ?)";
        Connection connection = null;

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);

            st.setString(1, product.getName());
            st.setBigDecimal(2, product.getPrice());
            st.setInt(3, product.getQuantity());

            int rows = st.executeUpdate();
            st.close();

            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }
    }

    //  SELECT ALL
    public List<Product> getAllProducts() {
        String sql = "SELECT product_id, name, price, quantity FROM product ORDER BY product_id";
        Connection connection = null;
        List<Product> list = new ArrayList<>();

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("name");
                BigDecimal price = rs.getBigDecimal("price");
                int qty = rs.getInt("quantity");

                list.add(new Product(id, name, price, qty));
            }

            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }

        return list;
    }

    //  UPDATE by id
    public boolean updateProduct(int id, String newName, BigDecimal newPrice, int newQuantity) {
        String sql = "UPDATE product SET name = ?, price = ?, quantity = ? WHERE product_id = ?";
        Connection connection = null;

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);

            st.setString(1, newName);
            st.setBigDecimal(2, newPrice);
            st.setInt(3, newQuantity);
            st.setInt(4, id);

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }
    }

    //  DELETE by id
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM product WHERE product_id = ?";
        Connection connection = null;

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }
    }

    //  SEARCH by name (ILIKE + %)
    public List<Product> searchByName(String part) {
        String sql = "SELECT product_id, name, price, quantity FROM product " +
                "WHERE name ILIKE ? ORDER BY product_id";
        Connection connection = null;
        List<Product> list = new ArrayList<>();

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, "%" + part + "%");

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("name"),
                        rs.getBigDecimal("price"),
                        rs.getInt("quantity")
                ));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }

        return list;
    }

    //  SEARCH by price range (BETWEEN) + sort
    public List<Product> searchByPriceRange(BigDecimal min, BigDecimal max) {
        String sql = "SELECT product_id, name, price, quantity FROM product " +
                "WHERE price BETWEEN ? AND ? ORDER BY price DESC";
        Connection connection = null;
        List<Product> list = new ArrayList<>();

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);
            st.setBigDecimal(1, min);
            st.setBigDecimal(2, max);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("name"),
                        rs.getBigDecimal("price"),
                        rs.getInt("quantity")
                ));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search range failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }

        return list;
    }

    //  SEARCH price >= X + sort
    public List<Product> searchByMinPrice(BigDecimal min) {
        String sql = "SELECT product_id, name, price, quantity FROM product " +
                "WHERE price >= ? ORDER BY price DESC";
        Connection connection = null;
        List<Product> list = new ArrayList<>();

        try {
            connection = DatabaseConnection.getConnection();
            PreparedStatement st = connection.prepareStatement(sql);
            st.setBigDecimal(1, min);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("name"),
                        rs.getBigDecimal("price"),
                        rs.getInt("quantity")
                ));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search min failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeQuietly(connection);
        }

        return list;
    }
}
