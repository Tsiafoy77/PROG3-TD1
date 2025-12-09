package org.hei;

import java.sql.*;
import java.time.Instant;
import java.util.*;

public class DataRetriever {
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/product_management_db",
                "product_manager_user",
                "123456"
        );
    }

    public List<Category> getAllCategories() {
        List<Category> result = new ArrayList<>();
        String sql = "SELECT id, name FROM product_category ORDER BY id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Category cat = new Category(rs.getInt("id"), rs.getString("name"));
                result.add(cat);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public List<Product> getProductList(int page, int size) {
        List<Product> result = new ArrayList<>();
        int offset = (page - 1) * size;
        String sql = "SELECT p.id, p.name, p.creation_datetime, pc.name as category_name " +
                "FROM product p " +
                "LEFT JOIN product_category pc ON p.id = pc.product_id " +
                "ORDER BY p.id LIMIT ? OFFSET ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, size);
            pstmt.setInt(2, offset);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Category cat = null;
                    String catName = rs.getString("category_name");
                    if (catName != null) {
                        cat = new Category(0, catName);
                    }

                    Product product = new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getTimestamp("creation_datetime").toInstant(),
                            cat
                    );
                    result.add(product);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName,
                                               Instant creationMin, Instant creationMax) {
        return getProductsByCriteria(productName, categoryName, creationMin, creationMax, 0, 0);
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName,
                                               Instant creationMin, Instant creationMax,
                                               int page, int size) {
        List<Product> result = new ArrayList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT DISTINCT p.id, p.name, p.creation_datetime ");
        sql.append("FROM product p ");
        sql.append("LEFT JOIN product_category pc ON p.id = pc.product_id ");
        sql.append("WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (productName != null && !productName.isEmpty()) {
            sql.append("AND p.name ILIKE ? ");
            params.add("%" + productName + "%");
        }

        if (categoryName != null && !categoryName.isEmpty()) {
            sql.append("AND pc.name ILIKE ? ");
            params.add("%" + categoryName + "%");
        }

        if (creationMin != null) {
            sql.append("AND p.creation_datetime >= ? ");
            params.add(Timestamp.from(creationMin));
        }

        if (creationMax != null) {
            sql.append("AND p.creation_datetime <= ? ");
            params.add(Timestamp.from(creationMax));
        }

        sql.append("ORDER BY p.id");

        if (page > 0 && size > 0) {
            sql.append(" LIMIT ? OFFSET ?");
            params.add(size);
            params.add((page - 1) * size);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getTimestamp("creation_datetime").toInstant(),
                            null
                    );
                    result.add(product);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}