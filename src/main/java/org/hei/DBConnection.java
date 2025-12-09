package org.hei;

import java.sql.*;
public class DBConnection {
    public Connection getDBConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/product_management_db",
                "product_manager_user", "123456"
        );
    }
}
